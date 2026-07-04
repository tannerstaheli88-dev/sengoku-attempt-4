/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Collection;

public class apb {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("warden_spawn_tracker").requires($$0 -> $$0.c(2))).then(eu.a("clear").executes($$0 -> apb.a((et)$$0.getSource(), (Collection<? extends cmx>)ImmutableList.of((Object)((et)$$0.getSource()).h()))))).then(eu.a("set").then(eu.a("warning_level", IntegerArgumentType.integer((int)0, (int)4)).executes($$0 -> apb.a((et)$$0.getSource(), (Collection<? extends cmx>)ImmutableList.of((Object)((et)$$0.getSource()).h()), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"warning_level"))))));
    }

    private static int a(et $$0, Collection<? extends cmx> $$12, int $$2) {
        for (cmx cmx2 : $$12) {
            cmx2.ab().ifPresent($$1 -> $$1.a($$2));
        }
        if ($$12.size() == 1) {
            $$0.a(() -> wz.a("commands.warden_spawn_tracker.set.success.single", ((cmx)$$12.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.warden_spawn_tracker.set.success.multiple", $$12.size()), true);
        }
        return $$12.size();
    }

    private static int a(et $$0, Collection<? extends cmx> $$1) {
        for (cmx cmx2 : $$1) {
            cmx2.ab().ifPresent(cmd::b);
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.warden_spawn_tracker.clear.success.single", ((cmx)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.warden_spawn_tracker.clear.success.multiple", $$1.size()), true);
        }
        return $$1.size();
    }
}

