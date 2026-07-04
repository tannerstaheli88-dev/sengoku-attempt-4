/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

public class apa {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.trigger.failed.unprimed"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.trigger.failed.invalid"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)eu.a("trigger").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("objective", fn.a()).suggests(($$0, $$1) -> apa.a((et)$$0.getSource(), $$1)).executes($$0 -> apa.a((et)$$0.getSource(), ((et)$$0.getSource()).h(), fn.a((CommandContext<et>)$$0, "objective")))).then(eu.a("add").then(eu.a("value", IntegerArgumentType.integer()).executes($$0 -> apa.a((et)$$0.getSource(), ((et)$$0.getSource()).h(), fn.a((CommandContext<et>)$$0, "objective"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"value")))))).then(eu.a("set").then(eu.a("value", IntegerArgumentType.integer()).executes($$0 -> apa.b((et)$$0.getSource(), ((et)$$0.getSource()).h(), fn.a((CommandContext<et>)$$0, "objective"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"value")))))));
    }

    public static CompletableFuture<Suggestions> a(et $$0, SuggestionsBuilder $$1) {
        bsr $$2 = $$0.f();
        ArrayList $$3 = Lists.newArrayList();
        if ($$2 != null) {
            alk $$4 = $$0.l().aK();
            for (exy $$5 : $$4.c()) {
                eyc $$6;
                if ($$5.c() != eyj.c || ($$6 = $$4.d($$2, $$5)) == null || $$6.b()) continue;
                $$3.add($$5.b());
            }
        }
        return ey.b($$3, $$1);
    }

    private static int a(et $$0, aqv $$1, exy $$2, int $$3) throws CommandSyntaxException {
        eye $$4 = apa.a($$0.l().aK(), (eyf)$$1, $$2);
        int $$5 = $$4.b($$3);
        $$0.a(() -> wz.a("commands.trigger.add.success", $$2.g(), $$3), true);
        return $$5;
    }

    private static int b(et $$0, aqv $$1, exy $$2, int $$3) throws CommandSyntaxException {
        eye $$4 = apa.a($$0.l().aK(), (eyf)$$1, $$2);
        $$4.a($$3);
        $$0.a(() -> wz.a("commands.trigger.set.success", $$2.g(), $$3), true);
        return $$3;
    }

    private static int a(et $$0, aqv $$1, exy $$2) throws CommandSyntaxException {
        eye $$3 = apa.a($$0.l().aK(), (eyf)$$1, $$2);
        int $$4 = $$3.b(1);
        $$0.a(() -> wz.a("commands.trigger.simple.success", $$2.g()), true);
        return $$4;
    }

    private static eye a(eyg $$0, eyf $$1, exy $$2) throws CommandSyntaxException {
        if ($$2.c() != eyj.c) {
            throw b.create();
        }
        eyc $$3 = $$0.d($$1, $$2);
        if ($$3 == null || $$3.b()) {
            throw a.create();
        }
        eye $$4 = $$0.c($$1, $$2);
        $$4.f();
        return $$4;
    }
}

