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

public class amj {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.deop.failed"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("deop").requires($$0 -> $$0.c(3))).then(eu.a("targets", fi.a()).suggests(($$0, $$1) -> ey.a(((et)$$0.getSource()).l().ah().l(), $$1)).executes($$0 -> amj.a((et)$$0.getSource(), fi.a((CommandContext<et>)$$0, "targets")))));
    }

    private static int a(et $$0, Collection<GameProfile> $$1) throws CommandSyntaxException {
        aur $$2 = $$0.l().ah();
        int $$3 = 0;
        for (GameProfile $$4 : $$1) {
            if (!$$2.f($$4)) continue;
            $$2.b($$4);
            ++$$3;
            $$0.a(() -> wz.a("commands.deop.success", new Object[]{((GameProfile)$$1.iterator().next()).getName()}), true);
        }
        if ($$3 == 0) {
            throw a.create();
        }
        $$0.l().a($$0);
        return $$3;
    }
}

