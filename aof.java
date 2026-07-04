/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

public class aof {
    public static void a(CommandDispatcher<et> $$02, boolean $$12) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("seed").requires($$1 -> !$$12 || $$1.c(2))).executes($$0 -> {
            long $$1 = ((et)$$0.getSource()).e().C();
            xn $$2 = xc.a(String.valueOf($$1));
            ((et)$$0.getSource()).a(() -> wz.a("commands.seed.success", $$2), false);
            return (int)$$1;
        }));
    }
}

