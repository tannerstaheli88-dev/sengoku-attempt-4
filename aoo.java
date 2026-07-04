/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

public class aoo {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("stop").requires($$0 -> $$0.c(4))).executes($$0 -> {
            ((et)$$0.getSource()).a(() -> wz.c("commands.stop.stopping"), true);
            ((et)$$0.getSource()).l().a(false);
            return 1;
        }));
    }
}

