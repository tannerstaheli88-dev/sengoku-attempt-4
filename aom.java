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
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import javax.annotation.Nullable;

public class aom {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.spectate.self"));
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("commands.spectate.not_spectator", $$0));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("spectate").requires($$0 -> $$0.c(2))).executes($$0 -> aom.a((et)$$0.getSource(), null, ((et)$$0.getSource()).h()))).then(((RequiredArgumentBuilder)eu.a("target", fg.a()).executes($$0 -> aom.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), ((et)$$0.getSource()).h()))).then(eu.a("player", fg.c()).executes($$0 -> aom.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "target"), fg.e((CommandContext<et>)$$0, "player"))))));
    }

    private static int a(et $$0, @Nullable bsr $$1, aqv $$2) throws CommandSyntaxException {
        if ($$2 == $$1) {
            throw a.create();
        }
        if ($$2.e.b() != dct.d) {
            throw b.create((Object)$$2.S_());
        }
        $$2.d($$1);
        if ($$1 != null) {
            $$0.a(() -> wz.a("commands.spectate.success.started", $$1.S_()), false);
        } else {
            $$0.a(() -> wz.c("commands.spectate.success.stopped"), false);
        }
        return 1;
    }
}

