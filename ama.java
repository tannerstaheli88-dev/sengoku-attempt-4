/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.net.InetAddresses
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  javax.annotation.Nullable
 */
import com.google.common.net.InetAddresses;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.List;
import javax.annotation.Nullable;

public class ama {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.banip.invalid"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.banip.failed"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("ban-ip").requires($$0 -> $$0.c(3))).then(((RequiredArgumentBuilder)eu.a("target", StringArgumentType.word()).executes($$0 -> ama.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"target"), null))).then(eu.a("reason", fk.a()).executes($$0 -> ama.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"target"), fk.a((CommandContext<et>)$$0, "reason"))))));
    }

    private static int a(et $$0, String $$1, @Nullable wz $$2) throws CommandSyntaxException {
        if (InetAddresses.isInetAddress((String)$$1)) {
            return ama.b($$0, $$1, $$2);
        }
        aqv $$3 = $$0.l().ah().a($$1);
        if ($$3 != null) {
            return ama.b($$0, $$3.B(), $$2);
        }
        throw a.create();
    }

    private static int b(et $$0, String $$1, @Nullable wz $$2) throws CommandSyntaxException {
        auo $$3 = $$0.l().ah().g();
        if ($$3.a($$1)) {
            throw b.create();
        }
        List<aqv> $$4 = $$0.l().ah().b($$1);
        aup $$5 = new aup($$1, null, $$0.c(), null, $$2 == null ? null : $$2.getString());
        $$3.a($$5);
        $$0.a(() -> wz.a("commands.banip.success", new Object[]{$$1, $$5.d()}), true);
        if (!$$4.isEmpty()) {
            $$0.a(() -> wz.a("commands.banip.info", $$4.size(), hi.a($$4)), true);
        }
        for (aqv $$6 : $$4) {
            $$6.c.a(wz.c("multiplayer.disconnect.ip_banned"));
        }
        return $$4.size();
    }
}

