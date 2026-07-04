/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;

public class anf {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.kick.owner.failed"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.kick.singleplayer.failed"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("kick").requires($$0 -> $$0.c(3))).then(((RequiredArgumentBuilder)eu.a("targets", fg.d()).executes($$0 -> anf.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), wz.c("multiplayer.disconnect.kicked")))).then(eu.a("reason", fk.a()).executes($$0 -> anf.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), fk.a((CommandContext<et>)$$0, "reason"))))));
    }

    private static int a(et $$0, Collection<aqv> $$1, wz $$2) throws CommandSyntaxException {
        if (!$$0.l().r()) {
            throw b.create();
        }
        int $$3 = 0;
        for (aqv $$4 : $$1) {
            if ($$0.l().a($$4.fX())) continue;
            $$4.c.a($$2);
            $$0.a(() -> wz.a("commands.kick.success", $$4.S_(), $$2), true);
            ++$$3;
        }
        if ($$3 == 0) {
            throw a.create();
        }
        return $$3;
    }
}

