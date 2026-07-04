/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  javax.annotation.Nullable
 */
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import javax.annotation.Nullable;

public class amc {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.ban.failed"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("ban").requires($$0 -> $$0.c(3))).then(((RequiredArgumentBuilder)eu.a("targets", fi.a()).executes($$0 -> amc.a((et)$$0.getSource(), fi.a((CommandContext<et>)$$0, "targets"), null))).then(eu.a("reason", fk.a()).executes($$0 -> amc.a((et)$$0.getSource(), fi.a((CommandContext<et>)$$0, "targets"), fk.a((CommandContext<et>)$$0, "reason"))))));
    }

    private static int a(et $$0, Collection<GameProfile> $$1, @Nullable wz $$2) throws CommandSyntaxException {
        auy $$3 = $$0.l().ah().f();
        int $$4 = 0;
        for (GameProfile $$5 : $$1) {
            if ($$3.a($$5)) continue;
            auz $$6 = new auz($$5, null, $$0.c(), null, $$2 == null ? null : $$2.getString());
            $$3.a($$6);
            ++$$4;
            $$0.a(() -> wz.a("commands.ban.success", wz.b($$5.getName()), $$6.d()), true);
            aqv $$7 = $$0.l().ah().a($$5.getId());
            if ($$7 == null) continue;
            $$7.c.a(wz.c("multiplayer.disconnect.banned"));
        }
        if ($$4 == 0) {
            throw a.create();
        }
        return $$4;
    }
}

