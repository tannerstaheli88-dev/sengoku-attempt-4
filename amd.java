/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Collection;
import java.util.Collections;

public class amd {
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("commands.bossbar.create.failed", $$0));
    private static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("commands.bossbar.unknown", $$0));
    private static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.bossbar.set.players.unchanged"));
    private static final SimpleCommandExceptionType e = new SimpleCommandExceptionType((Message)wz.c("commands.bossbar.set.name.unchanged"));
    private static final SimpleCommandExceptionType f = new SimpleCommandExceptionType((Message)wz.c("commands.bossbar.set.color.unchanged"));
    private static final SimpleCommandExceptionType g = new SimpleCommandExceptionType((Message)wz.c("commands.bossbar.set.style.unchanged"));
    private static final SimpleCommandExceptionType h = new SimpleCommandExceptionType((Message)wz.c("commands.bossbar.set.value.unchanged"));
    private static final SimpleCommandExceptionType i = new SimpleCommandExceptionType((Message)wz.c("commands.bossbar.set.max.unchanged"));
    private static final SimpleCommandExceptionType j = new SimpleCommandExceptionType((Message)wz.c("commands.bossbar.set.visibility.unchanged.hidden"));
    private static final SimpleCommandExceptionType k = new SimpleCommandExceptionType((Message)wz.c("commands.bossbar.set.visibility.unchanged.visible"));
    public static final SuggestionProvider<et> a = ($$0, $$1) -> ey.a(((et)$$0.getSource()).l().aN().a(), $$1);

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("bossbar").requires($$0 -> $$0.c(2))).then(eu.a("add").then(eu.a("id", fu.a()).then(eu.a("name", fc.a($$1)).executes($$0 -> amd.a((et)$$0.getSource(), fu.c((CommandContext<et>)$$0, "id"), fc.a((CommandContext<et>)$$0, "name"))))))).then(eu.a("remove").then(eu.a("id", fu.a()).suggests(a).executes($$0 -> amd.e((et)$$0.getSource(), amd.a((CommandContext<et>)$$0)))))).then(eu.a("list").executes($$0 -> amd.a((et)$$0.getSource())))).then(eu.a("set").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("id", fu.a()).suggests(a).then(eu.a("name").then(eu.a("name", fc.a($$1)).executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), fc.a((CommandContext<et>)$$0, "name")))))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("color").then(eu.a("pink").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.a.a)))).then(eu.a("blue").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.a.b)))).then(eu.a("red").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.a.c)))).then(eu.a("green").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.a.d)))).then(eu.a("yellow").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.a.e)))).then(eu.a("purple").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.a.f)))).then(eu.a("white").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.a.g))))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("style").then(eu.a("progress").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.b.a)))).then(eu.a("notched_6").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.b.b)))).then(eu.a("notched_10").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.b.c)))).then(eu.a("notched_12").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.b.d)))).then(eu.a("notched_20").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), bqh.b.e))))).then(eu.a("value").then(eu.a("value", IntegerArgumentType.integer((int)0)).executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"value")))))).then(eu.a("max").then(eu.a("max", IntegerArgumentType.integer((int)1)).executes($$0 -> amd.b((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"max")))))).then(eu.a("visible").then(eu.a("visible", BoolArgumentType.bool()).executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), BoolArgumentType.getBool((CommandContext)$$0, (String)"visible")))))).then(((LiteralArgumentBuilder)eu.a("players").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), Collections.emptyList()))).then(eu.a("targets", fg.d()).executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0), fg.d((CommandContext<et>)$$0, "targets")))))))).then(eu.a("get").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("id", fu.a()).suggests(a).then(eu.a("value").executes($$0 -> amd.a((et)$$0.getSource(), amd.a((CommandContext<et>)$$0))))).then(eu.a("max").executes($$0 -> amd.b((et)$$0.getSource(), amd.a((CommandContext<et>)$$0))))).then(eu.a("visible").executes($$0 -> amd.c((et)$$0.getSource(), amd.a((CommandContext<et>)$$0))))).then(eu.a("players").executes($$0 -> amd.d((et)$$0.getSource(), amd.a((CommandContext<et>)$$0)))))));
    }

    private static int a(et $$0, als $$1) {
        $$0.a(() -> wz.a("commands.bossbar.get.value", $$1.e(), $$1.c()), true);
        return $$1.c();
    }

    private static int b(et $$0, als $$1) {
        $$0.a(() -> wz.a("commands.bossbar.get.max", $$1.e(), $$1.d()), true);
        return $$1.d();
    }

    private static int c(et $$0, als $$1) {
        if ($$1.f()) {
            $$0.a(() -> wz.a("commands.bossbar.get.visible.visible", $$1.e()), true);
            return 1;
        }
        $$0.a(() -> wz.a("commands.bossbar.get.visible.hidden", $$1.e()), true);
        return 0;
    }

    private static int d(et $$0, als $$1) {
        if ($$1.g().isEmpty()) {
            $$0.a(() -> wz.a("commands.bossbar.get.players.none", $$1.e()), true);
        } else {
            $$0.a(() -> wz.a("commands.bossbar.get.players.some", $$1.e(), $$1.g().size(), xc.b($$1.g(), cmx::S_)), true);
        }
        return $$1.g().size();
    }

    private static int a(et $$0, als $$1, boolean $$2) throws CommandSyntaxException {
        if ($$1.f() == $$2) {
            if ($$2) {
                throw k.create();
            }
            throw j.create();
        }
        $$1.d($$2);
        if ($$2) {
            $$0.a(() -> wz.a("commands.bossbar.set.visible.success.visible", $$1.e()), true);
        } else {
            $$0.a(() -> wz.a("commands.bossbar.set.visible.success.hidden", $$1.e()), true);
        }
        return 0;
    }

    private static int a(et $$0, als $$1, int $$2) throws CommandSyntaxException {
        if ($$1.c() == $$2) {
            throw h.create();
        }
        $$1.a($$2);
        $$0.a(() -> wz.a("commands.bossbar.set.value.success", $$1.e(), $$2), true);
        return $$2;
    }

    private static int b(et $$0, als $$1, int $$2) throws CommandSyntaxException {
        if ($$1.d() == $$2) {
            throw i.create();
        }
        $$1.b($$2);
        $$0.a(() -> wz.a("commands.bossbar.set.max.success", $$1.e(), $$2), true);
        return $$2;
    }

    private static int a(et $$0, als $$1, bqh.a $$2) throws CommandSyntaxException {
        if ($$1.k().equals((Object)$$2)) {
            throw f.create();
        }
        $$1.a($$2);
        $$0.a(() -> wz.a("commands.bossbar.set.color.success", $$1.e()), true);
        return 0;
    }

    private static int a(et $$0, als $$1, bqh.b $$2) throws CommandSyntaxException {
        if ($$1.l().equals((Object)$$2)) {
            throw g.create();
        }
        $$1.a($$2);
        $$0.a(() -> wz.a("commands.bossbar.set.style.success", $$1.e()), true);
        return 0;
    }

    private static int a(et $$0, als $$1, wz $$2) throws CommandSyntaxException {
        xn $$3 = xc.a($$0, $$2, null, 0);
        if ($$1.i().equals($$3)) {
            throw e.create();
        }
        $$1.a($$3);
        $$0.a(() -> wz.a("commands.bossbar.set.name.success", $$1.e()), true);
        return 0;
    }

    private static int a(et $$0, als $$1, Collection<aqv> $$2) throws CommandSyntaxException {
        boolean $$3 = $$1.a($$2);
        if (!$$3) {
            throw d.create();
        }
        if ($$1.g().isEmpty()) {
            $$0.a(() -> wz.a("commands.bossbar.set.players.success.none", $$1.e()), true);
        } else {
            $$0.a(() -> wz.a("commands.bossbar.set.players.success.some", $$1.e(), $$2.size(), xc.b($$2, cmx::S_)), true);
        }
        return $$1.g().size();
    }

    private static int a(et $$0) {
        Collection<als> $$1 = $$0.l().aN().b();
        if ($$1.isEmpty()) {
            $$0.a(() -> wz.c("commands.bossbar.list.bars.none"), false);
        } else {
            $$0.a(() -> wz.a("commands.bossbar.list.bars.some", $$1.size(), xc.b($$1, als::e)), false);
        }
        return $$1.size();
    }

    private static int a(et $$0, akr $$1, wz $$2) throws CommandSyntaxException {
        alt $$3 = $$0.l().aN();
        if ($$3.a($$1) != null) {
            throw b.create((Object)$$1.toString());
        }
        als $$4 = $$3.a($$1, xc.a($$0, $$2, null, 0));
        $$0.a(() -> wz.a("commands.bossbar.create.success", $$4.e()), true);
        return $$3.b().size();
    }

    private static int e(et $$0, als $$1) {
        alt $$2 = $$0.l().aN();
        $$1.b();
        $$2.a($$1);
        $$0.a(() -> wz.a("commands.bossbar.remove.success", $$1.e()), true);
        return $$2.b().size();
    }

    public static als a(CommandContext<et> $$0) throws CommandSyntaxException {
        akr $$1 = fu.c($$0, "id");
        als $$2 = ((et)$$0.getSource()).l().aN().a($$1);
        if ($$2 == null) {
            throw c.create((Object)$$1.toString());
        }
        return $$2;
    }
}

