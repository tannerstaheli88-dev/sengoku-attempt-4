/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.HashSet;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;

public class aml {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("debugconfig").requires($$0 -> $$0.c(3))).then(eu.a("config").then(eu.a("target", fg.c()).executes($$0 -> aml.a((et)$$0.getSource(), fg.e((CommandContext<et>)$$0, "target")))))).then(eu.a("unconfig").then(eu.a("target", gj.a()).suggests(($$0, $$1) -> ey.b(aml.a(((et)$$0.getSource()).l()), $$1)).executes($$0 -> aml.a((et)$$0.getSource(), gj.a((CommandContext<et>)$$0, "target"))))));
    }

    private static Iterable<String> a(MinecraftServer $$0) {
        HashSet<String> $$1 = new HashSet<String>();
        for (vt $$2 : $$0.ai().e()) {
            wf wf2 = $$2.k();
            if (!(wf2 instanceof ars)) continue;
            ars $$3 = (ars)wf2;
            $$1.add($$3.j().getId().toString());
        }
        return $$1;
    }

    private static int a(et $$0, aqv $$1) {
        GameProfile $$2 = $$1.fX();
        $$1.c.n();
        $$0.a(() -> wz.b("Switched player " + $$2.getName() + "(" + String.valueOf($$2.getId()) + ") to config mode"), false);
        return 1;
    }

    private static int a(et $$0, UUID $$1) {
        for (vt $$2 : $$0.l().ai().e()) {
            ars $$3;
            wf wf2 = $$2.k();
            if (!(wf2 instanceof ars) || !($$3 = (ars)wf2).j().getId().equals($$1)) continue;
            $$3.m();
        }
        $$0.b(wz.b("Can't find player to unconfig"));
        return 0;
    }
}

