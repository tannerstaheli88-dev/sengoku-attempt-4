/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;

public class apd {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.whitelist.alreadyOn"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.whitelist.alreadyOff"));
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("commands.whitelist.add.failed"));
    private static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.whitelist.remove.failed"));

    public static void a(CommandDispatcher<et> $$03) {
        $$03.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("whitelist").requires($$0 -> $$0.c(3))).then(eu.a("on").executes($$0 -> apd.b((et)$$0.getSource())))).then(eu.a("off").executes($$0 -> apd.c((et)$$0.getSource())))).then(eu.a("list").executes($$0 -> apd.d((et)$$0.getSource())))).then(eu.a("add").then(eu.a("targets", fi.a()).suggests(($$02, $$12) -> {
            aur $$2 = ((et)$$02.getSource()).l().ah();
            return ey.b($$2.t().stream().filter($$1 -> !$$2.i().a($$1.fX())).map($$0 -> $$0.fX().getName()), $$12);
        }).executes($$0 -> apd.a((et)$$0.getSource(), fi.a((CommandContext<et>)$$0, "targets")))))).then(eu.a("remove").then(eu.a("targets", fi.a()).suggests(($$0, $$1) -> ey.a(((et)$$0.getSource()).l().ah().j(), $$1)).executes($$0 -> apd.b((et)$$0.getSource(), fi.a((CommandContext<et>)$$0, "targets")))))).then(eu.a("reload").executes($$0 -> apd.a((et)$$0.getSource()))));
    }

    private static int a(et $$0) {
        $$0.l().ah().a();
        $$0.a(() -> wz.c("commands.whitelist.reloaded"), true);
        $$0.l().a($$0);
        return 1;
    }

    private static int a(et $$0, Collection<GameProfile> $$1) throws CommandSyntaxException {
        ava $$2 = $$0.l().ah().i();
        int $$3 = 0;
        for (GameProfile $$4 : $$1) {
            if ($$2.a($$4)) continue;
            avb $$5 = new avb($$4);
            $$2.a($$5);
            $$0.a(() -> wz.a("commands.whitelist.add.success", wz.b($$4.getName())), true);
            ++$$3;
        }
        if ($$3 == 0) {
            throw c.create();
        }
        return $$3;
    }

    private static int b(et $$0, Collection<GameProfile> $$1) throws CommandSyntaxException {
        ava $$2 = $$0.l().ah().i();
        int $$3 = 0;
        for (GameProfile $$4 : $$1) {
            if (!$$2.a($$4)) continue;
            avb $$5 = new avb($$4);
            $$2.b($$5);
            $$0.a(() -> wz.a("commands.whitelist.remove.success", wz.b($$4.getName())), true);
            ++$$3;
        }
        if ($$3 == 0) {
            throw d.create();
        }
        $$0.l().a($$0);
        return $$3;
    }

    private static int b(et $$0) throws CommandSyntaxException {
        aur $$1 = $$0.l().ah();
        if ($$1.o()) {
            throw a.create();
        }
        $$1.a(true);
        $$0.a(() -> wz.c("commands.whitelist.enabled"), true);
        $$0.l().a($$0);
        return 1;
    }

    private static int c(et $$0) throws CommandSyntaxException {
        aur $$1 = $$0.l().ah();
        if (!$$1.o()) {
            throw b.create();
        }
        $$1.a(false);
        $$0.a(() -> wz.c("commands.whitelist.disabled"), true);
        return 1;
    }

    private static int d(et $$0) {
        String[] $$1 = $$0.l().ah().j();
        if ($$1.length == 0) {
            $$0.a(() -> wz.c("commands.whitelist.none"), false);
        } else {
            $$0.a(() -> wz.a("commands.whitelist.list", $$1.length, String.join((CharSequence)", ", $$1)), false);
        }
        return $$1.length;
    }
}

