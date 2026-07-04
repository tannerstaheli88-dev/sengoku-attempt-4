/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import java.util.List;

public class aoz {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.transfer.error.no_players"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("transfer").requires($$0 -> $$0.c(3))).then(((RequiredArgumentBuilder)eu.a("hostname", StringArgumentType.string()).executes($$0 -> aoz.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"hostname"), 25565, List.of(((et)$$0.getSource()).h())))).then(((RequiredArgumentBuilder)eu.a("port", IntegerArgumentType.integer((int)1, (int)65535)).executes($$0 -> aoz.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"hostname"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"port"), List.of(((et)$$0.getSource()).h())))).then(eu.a("players", fg.d()).executes($$0 -> aoz.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"hostname"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"port"), fg.f((CommandContext<et>)$$0, "players")))))));
    }

    private static int a(et $$0, String $$1, int $$2, Collection<aqv> $$3) throws CommandSyntaxException {
        if ($$3.isEmpty()) {
            throw a.create();
        }
        for (aqv $$4 : $$3) {
            $$4.c.b(new zw($$1, $$2));
        }
        if ($$3.size() == 1) {
            $$0.a(() -> wz.a("commands.transfer.success.single", ((aqv)$$3.iterator().next()).S_(), $$1, $$2), true);
        } else {
            $$0.a(() -> wz.a("commands.transfer.success.multiple", $$3.size(), $$1, $$2), true);
        }
        return $$3.size();
    }
}

