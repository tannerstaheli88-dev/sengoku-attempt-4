package com.shioh.sengoku.bounty;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.shioh.sengoku.util.ModAttachments;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** One player's minor bounties: the active one, each board's offer, and finished ones. */
public record BountyLog(Optional<Active> active, Map<String, BoardSlot> boards, List<BountyTarget> completed) {
    private static final float OFFER_CHANCE = 0.5F;
    private static final long MEETUP_TIME = 9000L; // villagers gather at the bell
    private static final int MAX_COMPLETED = 10;

    public record Active(BountyTarget target, String board, BountyLead lead) {
        static final Codec<Active> CODEC = RecordCodecBuilder.create(i -> i.group(
                BountyTarget.CODEC.fieldOf("target").forGetter(Active::target),
                Codec.STRING.fieldOf("board").forGetter(Active::board),
                BountyLead.CODEC.fieldOf("lead").forGetter(Active::lead)
        ).apply(i, Active::new));
    }

    public record BoardSlot(long lastMeetup, Optional<BountyTarget> offer) {
        static final Codec<BoardSlot> CODEC = RecordCodecBuilder.create(i -> i.group(
                Codec.LONG.fieldOf("last_meetup").forGetter(BoardSlot::lastMeetup),
                BountyTarget.CODEC.optionalFieldOf("offer").forGetter(BoardSlot::offer)
        ).apply(i, BoardSlot::new));
    }

    public static final BountyLog EMPTY = new BountyLog(Optional.empty(), Map.of(), List.of());

    public static final Codec<BountyLog> CODEC = RecordCodecBuilder.create(i -> i.group(
            Active.CODEC.optionalFieldOf("active").forGetter(BountyLog::active),
            Codec.unboundedMap(Codec.STRING, BoardSlot.CODEC).fieldOf("boards").forGetter(BountyLog::boards),
            BountyTarget.CODEC.listOf().fieldOf("completed").forGetter(BountyLog::completed)
    ).apply(i, BountyLog::new));

    public static BountyLog get(ServerPlayer player) {
        return player.getAttachedOrElse(ModAttachments.BOUNTY_LOG, EMPTY);
    }

    public static String boardKey(ServerLevel level, BlockPos anchor) {
        return level.dimension().location() + "|" + anchor.asLong();
    }

    /** Call when a player opens a board. Rolls at most once however many meetups were missed. */
    public static void refresh(ServerPlayer player, ServerLevel level, BlockPos anchor, boolean villageBoard) {
        if (!villageBoard) return;

        BountyLog log = get(player);
        String key = boardKey(level, anchor);
        long meetup = Math.floorDiv(level.getDayTime() - MEETUP_TIME, 24000L);
        BoardSlot slot = log.boards.get(key);
        Optional<BountyTarget> offer = slot == null ? Optional.empty() : slot.offer();

        if (slot == null || slot.lastMeetup() != meetup) {
            boolean activeFromHere = log.active.map(a -> a.board().equals(key)).orElse(false);
            if (offer.isEmpty() && !activeFromHere && player.getRandom().nextFloat() < OFFER_CHANCE) {
                offer = Optional.of(BountyTarget.roll(player.getRandom(), player.getUUID(), 0));
            }
            Map<String, BoardSlot> boards = new HashMap<>(log.boards);
            boards.put(key, new BoardSlot(meetup, offer));
            player.setAttached(ModAttachments.BOUNTY_LOG, new BountyLog(log.active, boards, log.completed));
        }

    }

    /** The tier locks in here. Returns false if there's already an active bounty or no offer. */
    public static boolean accept(ServerPlayer player, String key) {
        BountyLog log = get(player);
        BoardSlot slot = log.boards.get(key);
        if (log.active.isPresent() || slot == null || slot.offer().isEmpty()) return false;

        BountyTarget o = slot.offer().get();
        BountyTarget locked = new BountyTarget(o.contract(), o.holder(), o.texture(), o.name(), o.title(),
                BountyTarget.tierFor(player), o.type());
        Map<String, BoardSlot> boards = new HashMap<>(log.boards);
        boards.put(key, new BoardSlot(slot.lastMeetup(), Optional.empty()));
        player.setAttached(ModAttachments.BOUNTY_LOG,
                new BountyLog(Optional.of(new Active(locked, key,
                        BountyLead.roll(player.serverLevel(), locked))), boards, log.completed));
        return true;
    }

    public static void abandon(ServerPlayer player) {
        BountyLog log = get(player);
        player.setAttached(ModAttachments.BOUNTY_LOG, new BountyLog(Optional.empty(), log.boards, log.completed));
    }

    public static void complete(ServerPlayer player) {
        BountyLog log = get(player);
        if (log.active.isEmpty()) return;
        List<BountyTarget> done = new ArrayList<>(log.completed);
        done.add(0, log.active.get().target());
        if (done.size() > MAX_COMPLETED) done.remove(done.size() - 1);
        player.setAttached(ModAttachments.BOUNTY_LOG, new BountyLog(Optional.empty(), log.boards, done));
    }
}