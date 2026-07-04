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

public class anm {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.pardon.failed"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("pardon").requires($$0 -> $$0.c(3))).then(eu.a("targets", fi.a()).suggests(($$0, $$1) -> ey.a(((et)$$0.getSource()).l().ah().f().a(), $$1)).executes($$0 -> anm.a((et)$$0.getSource(), fi.a((CommandContext<et>)$$0, "targets")))));
    }

    private static int a(et $$0, Collection<GameProfile> $$1) throws CommandSyntaxException {
        auy $$2 = $$0.l().ah().f();
        int $$3 = 0;
        for (GameProfile $$4 : $$1) {
            if (!$$2.a($$4)) continue;
            $$2.c($$4);
            ++$$3;
            $$0.a(() -> wz.a("commands.pardon.success", wz.b($$4.getName())), true);
        }
        if ($$3 == 0) {
            throw a.create();
        }
        return $$3;
    }
}

