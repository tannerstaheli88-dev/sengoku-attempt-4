/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import java.util.function.Function;

public class anh {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("list").executes($$0 -> anh.a((et)$$0.getSource()))).then(eu.a("uuids").executes($$0 -> anh.b((et)$$0.getSource()))));
    }

    private static int a(et $$0) {
        return anh.a($$0, cmx::S_);
    }

    private static int b(et $$02) {
        return anh.a($$02, $$0 -> wz.a("commands.list.nameAndId", $$0.ah(), wz.a($$0.fX().getId())));
    }

    private static int a(et $$0, Function<aqv, wz> $$1) {
        aur $$2 = $$0.l().ah();
        List<aqv> $$3 = $$2.t();
        wz $$4 = xc.b($$3, $$1);
        $$0.a(() -> wz.a("commands.list.players", $$3.size(), $$2.n(), $$4), false);
        return $$3.size();
    }
}

