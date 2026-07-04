/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.BoolArgumentType;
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
import javax.annotation.Nullable;

public class anu {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.random.error.range_too_large"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.random.error.range_too_small"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("random").then(anu.a("value", false))).then(anu.a("roll", true))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("reset").requires($$0 -> $$0.c(2))).then(((LiteralArgumentBuilder)eu.a("*").executes($$0 -> anu.a((et)$$0.getSource()))).then(((RequiredArgumentBuilder)eu.a("seed", IntegerArgumentType.integer()).executes($$0 -> anu.a((et)$$0.getSource(), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"seed"), true, true))).then(((RequiredArgumentBuilder)eu.a("includeWorldSeed", BoolArgumentType.bool()).executes($$0 -> anu.a((et)$$0.getSource(), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"seed"), BoolArgumentType.getBool((CommandContext)$$0, (String)"includeWorldSeed"), true))).then(eu.a("includeSequenceId", BoolArgumentType.bool()).executes($$0 -> anu.a((et)$$0.getSource(), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"seed"), BoolArgumentType.getBool((CommandContext)$$0, (String)"includeWorldSeed"), BoolArgumentType.getBool((CommandContext)$$0, (String)"includeSequenceId")))))))).then(((RequiredArgumentBuilder)eu.a("sequence", fu.a()).suggests(anu::a).executes($$0 -> anu.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "sequence")))).then(((RequiredArgumentBuilder)eu.a("seed", IntegerArgumentType.integer()).executes($$0 -> anu.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "sequence"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"seed"), true, true))).then(((RequiredArgumentBuilder)eu.a("includeWorldSeed", BoolArgumentType.bool()).executes($$0 -> anu.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "sequence"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"seed"), BoolArgumentType.getBool((CommandContext)$$0, (String)"includeWorldSeed"), true))).then(eu.a("includeSequenceId", BoolArgumentType.bool()).executes($$0 -> anu.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "sequence"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"seed"), BoolArgumentType.getBool((CommandContext)$$0, (String)"includeWorldSeed"), BoolArgumentType.getBool((CommandContext)$$0, (String)"includeSequenceId")))))))));
    }

    private static LiteralArgumentBuilder<et> a(String $$02, boolean $$12) {
        return (LiteralArgumentBuilder)eu.a($$02).then(((RequiredArgumentBuilder)eu.a("range", fr.a()).executes($$1 -> anu.a((et)$$1.getSource(), fr.b.a((CommandContext<et>)$$1, "range"), null, $$12))).then(((RequiredArgumentBuilder)eu.a("sequence", fu.a()).suggests(anu::a).requires($$0 -> $$0.c(2))).executes($$1 -> anu.a((et)$$1.getSource(), fr.b.a((CommandContext<et>)$$1, "range"), fu.c((CommandContext<et>)$$1, "sequence"), $$12))));
    }

    private static CompletableFuture<Suggestions> a(CommandContext<et> $$0, SuggestionsBuilder $$12) {
        ArrayList $$22 = Lists.newArrayList();
        ((et)$$0.getSource()).e().L().a(($$1, $$2) -> $$22.add($$1.toString()));
        return ey.b($$22, $$12);
    }

    private static int a(et $$0, dh.d $$1, @Nullable akr $$2, boolean $$3) throws CommandSyntaxException {
        ayw $$5;
        if ($$2 != null) {
            ayw $$4 = $$0.e().a($$2);
        } else {
            $$5 = $$0.e().E_();
        }
        int $$6 = $$1.a().orElse(Integer.MIN_VALUE);
        int $$7 = $$1.b().orElse(Integer.MAX_VALUE);
        long $$8 = (long)$$7 - (long)$$6;
        if ($$8 == 0L) {
            throw b.create();
        }
        if ($$8 >= Integer.MAX_VALUE) {
            throw a.create();
        }
        int $$9 = ayo.b($$5, $$6, $$7);
        if ($$3) {
            $$0.l().ah().a(wz.a("commands.random.roll", $$0.b(), $$9, $$6, $$7), false);
        } else {
            $$0.a(() -> wz.a("commands.random.sample.success", $$9), false);
        }
        return $$9;
    }

    private static int a(et $$0, akr $$1) throws CommandSyntaxException {
        $$0.e().L().b($$1);
        $$0.a(() -> wz.a("commands.random.reset.success", wz.a($$1)), false);
        return 1;
    }

    private static int a(et $$0, akr $$1, int $$2, boolean $$3, boolean $$4) throws CommandSyntaxException {
        $$0.e().L().a($$1, $$2, $$3, $$4);
        $$0.a(() -> wz.a("commands.random.reset.success", wz.a($$1)), false);
        return 1;
    }

    private static int a(et $$0) {
        int $$1 = $$0.e().L().a();
        $$0.a(() -> wz.a("commands.random.reset.all.success", $$1), false);
        return $$1;
    }

    private static int a(et $$0, int $$1, boolean $$2, boolean $$3) {
        bqy $$4 = $$0.e().L();
        $$4.a($$1, $$2, $$3);
        int $$5 = $$4.a();
        $$0.a(() -> wz.a("commands.random.reset.all.success", $$5), false);
        return $$5;
    }
}

