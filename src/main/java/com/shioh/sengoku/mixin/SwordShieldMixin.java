package com.shioh.sengoku.mixin;

import com.shioh.sengoku.item.SweeplessItem;
import com.shioh.sengoku.system.PostureHandler;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class SwordShieldMixin {

    private boolean isBlockable(ItemStack stack) {
        return stack.getItem() instanceof SwordItem
                || stack.getItem() instanceof AxeItem
                || stack.getItem() instanceof MaceItem
                || stack.getItem() instanceof SweeplessItem;
    }

    /**
     * Returns true if the offhand item has its own meaningful "use" action
     * (wind charge, shield, food, etc.) that should take priority over
     * mainhand weapon-blocking when the player right-clicks.
     */
private boolean offhandWantsPriority(ItemStack offHand) {
    if (offHand.isEmpty()) {
        return false;
    }
    // Shield already handled separately above, but include for safety
    if (offHand.getItem() instanceof ShieldItem) {
        return true;
    }
    // If the offhand item is itself blockable (e.g. dual-wielding swords),
    // don't treat it as a priority interrupt — let mainhand block normally.
    if (isBlockable(offHand)) {
        return false;
    }
    // Any other non-empty offhand item (wind charge, bow, food, potion,
    // crossbow, throwables, etc.) should get first crack at the interaction —
    // don't gate this on UseAnim, since direct-action items like WindChargeItem
    // use NONE and never call startUsingItem in the first place.
    return true;
}

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void sengoku$use(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
        ItemStack stack = player.getItemInHand(hand);
        if (isBlockable(stack)) {

            ItemStack mainHand = player.getMainHandItem();
            ItemStack offHand = player.getOffhandItem();

            // ⛔ Shield always takes priority - let vanilla handle it
            if (mainHand.getItem() instanceof ShieldItem || offHand.getItem() instanceof ShieldItem) {
                return;
            }

            // ⛔ Only relevant when blocking is attempted via the MAIN hand.
            // If the offhand has something more important to do (wind charge, etc.),
            // pass so vanilla's interaction logic falls through to the offhand item.
            if (hand == InteractionHand.MAIN_HAND && offhandWantsPriority(offHand)) {
                return;
            }

            // ⛔ if posture is broken, don't enter using state
            if (PostureHandler.isGuardBroken(player)) {
                cir.setReturnValue(InteractionResultHolder.pass(stack));
                return;
            }

            // Better Combat gates right-click item-use behind its attack-speed/upswing
            // state, which makes blocking feel unusably clunky right after a slow
            // weapon's swing. Better Combat exposes a stable public API for this exact
            // situation: adding its vanilla entity command tag temporarily disables its
            // combat gating for this player, and it self-removes a moment later. This
            // avoids mixin-ing into any Better Combat internal class entirely.
            try {
                player.addTag("bettercombat_disabled");
            } catch (Throwable ignored) {
                // Better Combat not present — safe to no-op.
            }

            player.startUsingItem(hand);
            cir.setReturnValue(InteractionResultHolder.consume(stack));
        }
    }

    @Inject(method = "getUseAnimation", at = @At("HEAD"), cancellable = true)
    private void sengoku$getUseAnimation(ItemStack stack, CallbackInfoReturnable<UseAnim> cir) {
        if (isBlockable(stack)) {
            cir.setReturnValue(UseAnim.BLOCK);
        }
    }

    @Inject(method = "getUseDuration", at = @At("HEAD"), cancellable = true)
    private void sengoku$getUseDuration(ItemStack stack, LivingEntity entity, CallbackInfoReturnable<Integer> cir) {
        if (isBlockable(stack)) {
            if (entity instanceof Player p && PostureHandler.isGuardBroken(p)) {
                cir.setReturnValue(0);
                return;
            }
            cir.setReturnValue(72000); // same as shield
        }
    }
}