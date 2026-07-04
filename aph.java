/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Iterables
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class aph {
    private static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.data.merge.failed"));
    private static final DynamicCommandExceptionType e = new DynamicCommandExceptionType($$0 -> wz.b("commands.data.get.invalid", $$0));
    private static final DynamicCommandExceptionType f = new DynamicCommandExceptionType($$0 -> wz.b("commands.data.get.unknown", $$0));
    private static final SimpleCommandExceptionType g = new SimpleCommandExceptionType((Message)wz.c("commands.data.get.multiple"));
    private static final DynamicCommandExceptionType h = new DynamicCommandExceptionType($$0 -> wz.b("commands.data.modify.expected_object", $$0));
    private static final DynamicCommandExceptionType i = new DynamicCommandExceptionType($$0 -> wz.b("commands.data.modify.expected_value", $$0));
    private static final Dynamic2CommandExceptionType j = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.data.modify.invalid_substring", $$0, $$1));
    public static final List<Function<String, c>> a = ImmutableList.of(api.a, apf.a, apj.a);
    public static final List<c> b = (List)a.stream().map($$0 -> (c)$$0.apply("target")).collect(ImmutableList.toImmutableList());
    public static final List<c> c = (List)a.stream().map($$0 -> (c)$$0.apply("source")).collect(ImmutableList.toImmutableList());

    public static void a(CommandDispatcher<et> $$03) {
        LiteralArgumentBuilder $$1 = (LiteralArgumentBuilder)eu.a("data").requires($$0 -> $$0.c(2));
        for (c $$2 : b) {
            ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)$$1.then($$2.a((ArgumentBuilder<et, ?>)eu.a("merge"), $$12 -> $$12.then(eu.a("nbt", fd.a()).executes($$1 -> aph.a((et)$$1.getSource(), $$2.a((CommandContext<et>)$$1), fd.a($$1, "nbt"))))))).then($$2.a((ArgumentBuilder<et, ?>)eu.a("get"), $$12 -> $$12.executes($$1 -> aph.a((et)$$1.getSource(), $$2.a((CommandContext<et>)$$1))).then(((RequiredArgumentBuilder)eu.a("path", fl.a()).executes($$1 -> aph.b((et)$$1.getSource(), $$2.a((CommandContext<et>)$$1), fl.a((CommandContext<et>)$$1, "path")))).then(eu.a("scale", DoubleArgumentType.doubleArg()).executes($$1 -> aph.a((et)$$1.getSource(), $$2.a((CommandContext<et>)$$1), fl.a((CommandContext<et>)$$1, "path"), DoubleArgumentType.getDouble((CommandContext)$$1, (String)"scale")))))))).then($$2.a((ArgumentBuilder<et, ?>)eu.a("remove"), $$12 -> $$12.then(eu.a("path", fl.a()).executes($$1 -> aph.a((et)$$1.getSource(), $$2.a((CommandContext<et>)$$1), fl.a((CommandContext<et>)$$1, "path"))))))).then(aph.a((ArgumentBuilder<et, ?> $$02, b $$12) -> $$02.then(eu.a("insert").then(eu.a("index", IntegerArgumentType.integer()).then($$12.create(($$0, $$1, $$2, $$3) -> $$2.a(IntegerArgumentType.getInteger((CommandContext)$$0, (String)"index"), $$1, $$3))))).then(eu.a("prepend").then($$12.create(($$0, $$1, $$2, $$3) -> $$2.a(0, $$1, $$3)))).then(eu.a("append").then($$12.create(($$0, $$1, $$2, $$3) -> $$2.a(-1, $$1, $$3)))).then(eu.a("set").then($$12.create(($$0, $$1, $$2, $$3) -> $$2.a((uy)$$1, (uy)Iterables.getLast((Iterable)$$3))))).then(eu.a("merge").then($$12.create(($$0, $$1, $$2, $$3) -> {
                ub $$4 = new ub();
                for (uy $$5 : $$3) {
                    if (fl.g.a($$5, 0)) {
                        throw fl.b.create();
                    }
                    if ($$5 instanceof ub) {
                        ub $$6 = (ub)$$5;
                        $$4.a($$6);
                        continue;
                    }
                    throw h.create((Object)$$5);
                }
                List<uy> $$7 = $$2.a((uy)$$1, ub::new);
                int $$8 = 0;
                for (uy $$9 : $$7) {
                    void $$11;
                    if (!($$9 instanceof ub)) {
                        throw h.create((Object)$$9);
                    }
                    ub $$10 = (ub)$$9;
                    ub $$12 = $$11.i();
                    $$11.a($$4);
                    $$8 += $$12.equals($$11) ? 0 : 1;
                }
                return $$8;
            })))));
        }
        $$03.register($$1);
    }

    private static String a(uy $$0) throws CommandSyntaxException {
        if ($$0.c().d()) {
            return $$0.s_();
        }
        throw i.create((Object)$$0);
    }

    private static List<uy> a(List<uy> $$0, d $$1) throws CommandSyntaxException {
        ArrayList<uy> $$2 = new ArrayList<uy>($$0.size());
        for (uy $$3 : $$0) {
            String $$4 = aph.a($$3);
            $$2.add(uw.a($$1.process($$4)));
        }
        return $$2;
    }

    private static ArgumentBuilder<et, ?> a(BiConsumer<ArgumentBuilder<et, ?>, b> $$0) {
        LiteralArgumentBuilder<et> $$1 = eu.a("modify");
        for (c $$2 : b) {
            $$2.a((ArgumentBuilder<et, ?>)$$1, $$22 -> {
                RequiredArgumentBuilder<et, fl.g> $$3 = eu.a("targetPath", fl.a());
                for (c $$4 : c) {
                    $$0.accept((ArgumentBuilder<et, ?>)$$3, $$2 -> $$4.a((ArgumentBuilder<et, ?>)eu.a("from"), $$32 -> $$32.executes($$3 -> aph.a((CommandContext<et>)$$3, $$2, $$2, aph.a((CommandContext<et>)$$3, $$4))).then(eu.a("sourcePath", fl.a()).executes($$3 -> aph.a((CommandContext<et>)$$3, $$2, $$2, aph.b((CommandContext<et>)$$3, $$4))))));
                    $$0.accept((ArgumentBuilder<et, ?>)$$3, $$2 -> $$4.a((ArgumentBuilder<et, ?>)eu.a("string"), $$32 -> $$32.executes($$3 -> aph.a((CommandContext<et>)$$3, $$2, $$2, aph.a(aph.a((CommandContext<et>)$$3, $$4), (String $$0) -> $$0))).then(((RequiredArgumentBuilder)eu.a("sourcePath", fl.a()).executes($$3 -> aph.a((CommandContext<et>)$$3, $$2, $$2, aph.a(aph.b((CommandContext<et>)$$3, $$4), (String $$0) -> $$0)))).then(((RequiredArgumentBuilder)eu.a("start", IntegerArgumentType.integer()).executes($$3 -> aph.a((CommandContext<et>)$$3, $$2, $$2, aph.a(aph.b((CommandContext<et>)$$3, $$4), (String $$1) -> aph.a($$1, IntegerArgumentType.getInteger((CommandContext)$$3, (String)"start")))))).then(eu.a("end", IntegerArgumentType.integer()).executes($$3 -> aph.a((CommandContext<et>)$$3, $$2, $$2, aph.a(aph.b((CommandContext<et>)$$3, $$4), (String $$1) -> aph.b($$1, IntegerArgumentType.getInteger((CommandContext)$$3, (String)"start"), IntegerArgumentType.getInteger((CommandContext)$$3, (String)"end"))))))))));
                }
                $$0.accept((ArgumentBuilder<et, ?>)$$3, $$1 -> eu.a("value").then(eu.a("value", fm.a()).executes($$2 -> {
                    List<uy> $$3 = Collections.singletonList(fm.a($$2, "value"));
                    return aph.a((CommandContext<et>)$$2, $$2, $$1, $$3);
                })));
                return $$22.then($$3);
            });
        }
        return $$1;
    }

    private static String a(String $$0, int $$1, int $$2) throws CommandSyntaxException {
        if ($$1 < 0 || $$2 > $$0.length() || $$1 > $$2) {
            throw j.create((Object)$$1, (Object)$$2);
        }
        return $$0.substring($$1, $$2);
    }

    private static String b(String $$0, int $$1, int $$2) throws CommandSyntaxException {
        int $$3 = $$0.length();
        int $$4 = aph.a($$1, $$3);
        int $$5 = aph.a($$2, $$3);
        return aph.a($$0, $$4, $$5);
    }

    private static String a(String $$0, int $$1) throws CommandSyntaxException {
        int $$2 = $$0.length();
        return aph.a($$0, aph.a($$1, $$2), $$2);
    }

    private static int a(int $$0, int $$1) {
        return $$0 >= 0 ? $$0 : $$1 + $$0;
    }

    private static List<uy> a(CommandContext<et> $$0, c $$1) throws CommandSyntaxException {
        apg $$2 = $$1.a($$0);
        return Collections.singletonList($$2.a());
    }

    private static List<uy> b(CommandContext<et> $$0, c $$1) throws CommandSyntaxException {
        apg $$2 = $$1.a($$0);
        fl.g $$3 = fl.a($$0, "sourcePath");
        return $$3.a($$2.a());
    }

    private static int a(CommandContext<et> $$0, c $$1, a $$2, List<uy> $$3) throws CommandSyntaxException {
        apg $$4 = $$1.a($$0);
        fl.g $$5 = fl.a($$0, "targetPath");
        ub $$6 = $$4.a();
        int $$7 = $$2.modify($$0, $$6, $$5, $$3);
        if ($$7 == 0) {
            throw d.create();
        }
        $$4.a($$6);
        ((et)$$0.getSource()).a(() -> $$4.b(), true);
        return $$7;
    }

    private static int a(et $$0, apg $$1, fl.g $$2) throws CommandSyntaxException {
        ub $$3 = $$1.a();
        int $$4 = $$2.c($$3);
        if ($$4 == 0) {
            throw d.create();
        }
        $$1.a($$3);
        $$0.a(() -> $$1.b(), true);
        return $$4;
    }

    public static uy a(fl.g $$0, apg $$1) throws CommandSyntaxException {
        List<uy> $$2 = $$0.a($$1.a());
        Iterator $$3 = $$2.iterator();
        uy $$4 = (uy)$$3.next();
        if ($$3.hasNext()) {
            throw g.create();
        }
        return $$4;
    }

    /*
     * WARNING - void declaration
     */
    private static int b(et $$0, apg $$1, fl.g $$2) throws CommandSyntaxException {
        void $$8;
        uy $$3 = aph.a($$2, $$1);
        if ($$3 instanceof ur) {
            int $$4 = ayo.a(((ur)$$3).j());
        } else if ($$3 instanceof ua) {
            int $$5 = ((ua)$$3).size();
        } else if ($$3 instanceof ub) {
            int $$6 = ((ub)$$3).f();
        } else if ($$3 instanceof uw) {
            int $$7 = $$3.s_().length();
        } else {
            throw f.create((Object)$$2.toString());
        }
        $$0.a(() -> $$1.a($$3), false);
        return (int)$$8;
    }

    private static int a(et $$0, apg $$1, fl.g $$2, double $$3) throws CommandSyntaxException {
        uy $$4 = aph.a($$2, $$1);
        if (!($$4 instanceof ur)) {
            throw e.create((Object)$$2.toString());
        }
        int $$5 = ayo.a(((ur)$$4).j() * $$3);
        $$0.a(() -> $$1.a($$2, $$3, $$5), false);
        return $$5;
    }

    private static int a(et $$0, apg $$1) throws CommandSyntaxException {
        ub $$2 = $$1.a();
        $$0.a(() -> $$1.a((uy)$$2), false);
        return 1;
    }

    private static int a(et $$0, apg $$1, ub $$2) throws CommandSyntaxException {
        ub $$3 = $$1.a();
        if (fl.g.a($$2, 0)) {
            throw fl.b.create();
        }
        ub $$4 = $$3.i().a($$2);
        if ($$3.equals($$4)) {
            throw d.create();
        }
        $$1.a($$4);
        $$0.a(() -> $$1.b(), true);
        return 1;
    }

    public static interface c {
        public apg a(CommandContext<et> var1) throws CommandSyntaxException;

        public ArgumentBuilder<et, ?> a(ArgumentBuilder<et, ?> var1, Function<ArgumentBuilder<et, ?>, ArgumentBuilder<et, ?>> var2);
    }

    @FunctionalInterface
    static interface d {
        public String process(String var1) throws CommandSyntaxException;
    }

    @FunctionalInterface
    static interface a {
        public int modify(CommandContext<et> var1, ub var2, fl.g var3, List<uy> var4) throws CommandSyntaxException;
    }

    @FunctionalInterface
    static interface b {
        public ArgumentBuilder<et, ?> create(a var1);
    }
}

