/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class ami {
    private static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("commands.datapack.unknown", $$0));
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("commands.datapack.enable.failed", $$0));
    private static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("commands.datapack.disable.failed", $$0));
    private static final DynamicCommandExceptionType d = new DynamicCommandExceptionType($$0 -> wz.b("commands.datapack.disable.failed.feature", $$0));
    private static final Dynamic2CommandExceptionType e = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.datapack.enable.failed.no_flags", $$0, $$1));
    private static final SuggestionProvider<et> f = ($$0, $$1) -> ey.b(((et)$$0.getSource()).l().aG().d().stream().map(StringArgumentType::escapeIfRequired), $$1);
    private static final SuggestionProvider<et> g = ($$0, $$12) -> {
        atp $$2 = ((et)$$0.getSource()).l().aG();
        Collection<String> $$3 = $$2.d();
        cpl $$4 = ((et)$$0.getSource()).w();
        return ey.b($$2.c().stream().filter($$1 -> $$1.e().a($$4)).map(atm::g).filter($$1 -> !$$3.contains($$1)).map(StringArgumentType::escapeIfRequired), $$12);
    };

    public static void a(CommandDispatcher<et> $$03) {
        $$03.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("datapack").requires($$0 -> $$0.c(2))).then(eu.a("enable").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("name", StringArgumentType.string()).suggests(g).executes($$02 -> ami.a((et)$$02.getSource(), ami.a((CommandContext<et>)$$02, "name", true), (List<atm> $$0, atm $$1) -> $$1.k().a($$0, $$1, atm::h, false)))).then(eu.a("after").then(eu.a("existing", StringArgumentType.string()).suggests(f).executes($$0 -> ami.a((et)$$0.getSource(), ami.a((CommandContext<et>)$$0, "name", true), (List<atm> $$1, atm $$2) -> $$1.add($$1.indexOf(ami.a((CommandContext<et>)$$0, "existing", false)) + 1, $$2)))))).then(eu.a("before").then(eu.a("existing", StringArgumentType.string()).suggests(f).executes($$0 -> ami.a((et)$$0.getSource(), ami.a((CommandContext<et>)$$0, "name", true), (List<atm> $$1, atm $$2) -> $$1.add($$1.indexOf(ami.a((CommandContext<et>)$$0, "existing", false)), $$2)))))).then(eu.a("last").executes($$0 -> ami.a((et)$$0.getSource(), ami.a((CommandContext<et>)$$0, "name", true), List::add)))).then(eu.a("first").executes($$02 -> ami.a((et)$$02.getSource(), ami.a((CommandContext<et>)$$02, "name", true), (List<atm> $$0, atm $$1) -> $$0.add(0, $$1))))))).then(eu.a("disable").then(eu.a("name", StringArgumentType.string()).suggests(f).executes($$0 -> ami.a((et)$$0.getSource(), ami.a((CommandContext<et>)$$0, "name", false)))))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("list").executes($$0 -> ami.a((et)$$0.getSource()))).then(eu.a("available").executes($$0 -> ami.b((et)$$0.getSource())))).then(eu.a("enabled").executes($$0 -> ami.c((et)$$0.getSource())))));
    }

    private static int a(et $$0, atm $$1, a $$2) throws CommandSyntaxException {
        atp $$3 = $$0.l().aG();
        ArrayList $$4 = Lists.newArrayList($$3.f());
        $$2.apply($$4, $$1);
        $$0.a(() -> wz.a("commands.datapack.modify.enable", $$1.a(true)), true);
        anw.a($$4.stream().map(atm::g).collect(Collectors.toList()), $$0);
        return $$4.size();
    }

    private static int a(et $$0, atm $$1) {
        atp $$2 = $$0.l().aG();
        ArrayList $$3 = Lists.newArrayList($$2.f());
        $$3.remove($$1);
        $$0.a(() -> wz.a("commands.datapack.modify.disable", $$1.a(true)), true);
        anw.a($$3.stream().map(atm::g).collect(Collectors.toList()), $$0);
        return $$3.size();
    }

    private static int a(et $$0) {
        return ami.c($$0) + ami.b($$0);
    }

    private static int b(et $$0) {
        atp $$1 = $$0.l().aG();
        $$1.a();
        Collection<atm> $$22 = $$1.f();
        Collection<atm> $$3 = $$1.c();
        cpl $$4 = $$0.w();
        List<atm> $$5 = $$3.stream().filter($$2 -> !$$22.contains($$2) && $$2.e().a($$4)).toList();
        if ($$5.isEmpty()) {
            $$0.a(() -> wz.c("commands.datapack.list.available.none"), false);
        } else {
            $$0.a(() -> wz.a("commands.datapack.list.available.success", $$5.size(), xc.b($$5, (T $$0) -> $$0.a(false))), false);
        }
        return $$5.size();
    }

    private static int c(et $$0) {
        atp $$1 = $$0.l().aG();
        $$1.a();
        Collection<atm> $$2 = $$1.f();
        if ($$2.isEmpty()) {
            $$0.a(() -> wz.c("commands.datapack.list.enabled.none"), false);
        } else {
            $$0.a(() -> wz.a("commands.datapack.list.enabled.success", $$2.size(), xc.b($$2, (T $$0) -> $$0.a(true))), false);
        }
        return $$2.size();
    }

    private static atm a(CommandContext<et> $$0, String $$1, boolean $$2) throws CommandSyntaxException {
        String $$3 = StringArgumentType.getString($$0, (String)$$1);
        atp $$4 = ((et)$$0.getSource()).l().aG();
        atm $$5 = $$4.c($$3);
        if ($$5 == null) {
            throw a.create((Object)$$3);
        }
        boolean $$6 = $$4.f().contains($$5);
        if ($$2 && $$6) {
            throw b.create((Object)$$3);
        }
        if (!$$2 && !$$6) {
            throw c.create((Object)$$3);
        }
        cpl $$7 = ((et)$$0.getSource()).w();
        cpl $$8 = $$5.e();
        if (!$$2 && !$$8.b() && $$5.l() == atq.d) {
            throw d.create((Object)$$3);
        }
        if (!$$8.a($$7)) {
            throw e.create((Object)$$3, (Object)cpn.a($$7, $$8));
        }
        return $$5;
    }

    static interface a {
        public void apply(List<atm> var1, atm var2) throws CommandSyntaxException;
    }
}

