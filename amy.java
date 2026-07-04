/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.context.ContextChain
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.datafixers.util.Pair
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.datafixers.util.Pair;
import java.util.Collection;
import javax.annotation.Nullable;

public class amy {
    private static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("commands.function.error.argument_not_compound", $$0));
    static final DynamicCommandExceptionType d = new DynamicCommandExceptionType($$0 -> wz.b("commands.function.scheduled.no_functions", $$0));
    @VisibleForTesting
    public static final Dynamic2CommandExceptionType a = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.function.instantiationFailure", $$0, $$1));
    public static final SuggestionProvider<et> b = ($$0, $$1) -> {
        alg $$2 = ((et)$$0.getSource()).l().aF();
        ey.a($$2.e(), $$1, "#");
        return ey.a($$2.d(), $$1);
    };
    static final b<et> e = new b<et>(){

        @Override
        public void a(et $$0, akr $$1, int $$2) {
            $$0.a(() -> wz.a("commands.function.result", wz.a($$1), $$2), true);
        }
    };

    public static void a(CommandDispatcher<et> $$02) {
        LiteralArgumentBuilder<et> $$12 = eu.a("with");
        for (final aph.c $$2 : aph.c) {
            $$2.a((ArgumentBuilder<et, ?>)$$12, $$1 -> $$1.executes((Command)new c(){

                @Override
                protected ub a(CommandContext<et> $$0) throws CommandSyntaxException {
                    return $$2.a($$0).a();
                }
            }).then(eu.a("path", fl.a()).executes((Command)new c(){

                @Override
                protected ub a(CommandContext<et> $$0) throws CommandSyntaxException {
                    return amy.a(fl.a($$0, "path"), $$2.a($$0));
                }
            })));
        }
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("function").requires($$0 -> $$0.c(2))).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("name", hb.a()).suggests(b).executes((Command)new c(){

            @Override
            @Nullable
            protected ub a(CommandContext<et> $$0) {
                return null;
            }
        })).then(eu.a("arguments", fd.a()).executes((Command)new c(){

            @Override
            protected ub a(CommandContext<et> $$0) {
                return fd.a($$0, "arguments");
            }
        }))).then($$12)));
    }

    static ub a(fl.g $$0, apg $$1) throws CommandSyntaxException {
        uy $$2 = aph.a($$0, $$1);
        if ($$2 instanceof ub) {
            ub $$3 = (ub)$$2;
            return $$3;
        }
        throw c.create((Object)$$2.c().a());
    }

    public static et a(et $$0) {
        return $$0.a().b(2);
    }

    public static <T extends ev<T>> void a(Collection<ig<T>> $$0, @Nullable ub $$1, T $$2, T $$3, ht<T> $$4, b<T> $$5, hn $$6) throws CommandSyntaxException {
        if ($$6.c()) {
            amy.a($$0, $$1, $$2, $$3, $$4, $$5);
        } else {
            amy.b($$0, $$1, $$2, $$3, $$4, $$5);
        }
    }

    private static <T extends ev<T>> void a(@Nullable ub $$0, ht<T> $$1, CommandDispatcher<T> $$2, T $$3, ig<T> $$4, akr $$5, eq $$6, boolean $$7) throws CommandSyntaxException {
        try {
            ii<T> $$8 = $$4.a($$0, $$2);
            $$1.a(new hz<T>($$8, $$6, $$7).bind($$3));
        }
        catch (ew $$9) {
            throw a.create((Object)$$5, (Object)$$9.a());
        }
    }

    private static <T extends ev<T>> eq a(T $$0, b<T> $$1, akr $$2, eq $$3) {
        if ($$0.y()) {
            return $$3;
        }
        return ($$4, $$5) -> {
            $$1.a($$0, $$2, $$5);
            $$3.onResult($$4, $$5);
        };
    }

    private static <T extends ev<T>> void a(Collection<ig<T>> $$0, @Nullable ub $$1, T $$2, T $$3, ht<T> $$4, b<T> $$5) throws CommandSyntaxException {
        CommandDispatcher<T> $$6 = $$2.x();
        T $$7 = $$3.a_();
        eq $$8 = eq.chain($$2.p(), $$4.b().d());
        for (ig<T> $$9 : $$0) {
            akr $$10 = $$9.a();
            eq $$11 = amy.a($$2, $$5, $$10, $$8);
            amy.a($$1, $$4, $$6, $$7, $$9, $$10, $$11, true);
        }
        $$4.a(ic.a());
    }

    private static <T extends ev<T>> void b(Collection<ig<T>> $$0, @Nullable ub $$12, T $$22, T $$32, ht<T> $$4, b<T> $$5) throws CommandSyntaxException {
        CommandDispatcher<T> $$6 = $$22.x();
        T $$7 = $$32.a_();
        eq $$8 = $$22.p();
        if ($$0.isEmpty()) {
            return;
        }
        if ($$0.size() == 1) {
            ig<T> $$9 = $$0.iterator().next();
            akr $$10 = $$9.a();
            eq $$11 = amy.a($$22, $$5, $$10, $$8);
            amy.a($$12, $$4, $$6, $$7, $$9, $$10, $$11, false);
        } else if ($$8 == eq.a) {
            for (ig<T> $$122 : $$0) {
                akr $$13 = $$122.a();
                eq $$14 = amy.a($$22, $$5, $$13, $$8);
                amy.a($$12, $$4, $$6, $$7, $$122, $$13, $$14, false);
            }
        } else {
            class A {
                boolean a;
                int b;

                A() {
                }

                public void a(int $$0) {
                    this.a = true;
                    this.b += $$0;
                }
            }
            A $$15 = new A();
            eq $$16 = ($$1, $$2) -> $$15.a($$2);
            for (ig<T> $$17 : $$0) {
                akr $$18 = $$17.a();
                eq $$19 = amy.a($$22, $$5, $$18, $$16);
                amy.a($$12, $$4, $$6, $$7, $$17, $$18, $$19, false);
            }
            $$4.a(($$2, $$3) -> {
                if ($$0.a) {
                    $$8.onSuccess($$0.b);
                }
            });
        }
    }

    public static interface b<T> {
        public void a(T var1, akr var2, int var3);
    }

    static abstract class c
    extends hp.b<et>
    implements hp.a<et> {
        c() {
        }

        @Nullable
        protected abstract ub a(CommandContext<et> var1) throws CommandSyntaxException;

        @Override
        public void a(et $$0, ContextChain<et> $$1, hn $$2, ht<et> $$3) throws CommandSyntaxException {
            CommandContext $$4 = $$1.getTopContext().copyFor((Object)$$0);
            Pair<akr, Collection<ig<et>>> $$5 = hb.c((CommandContext<et>)$$4, "name");
            Collection $$6 = (Collection)$$5.getSecond();
            if ($$6.isEmpty()) {
                throw d.create((Object)wz.a((akr)$$5.getFirst()));
            }
            ub $$7 = this.a((CommandContext<et>)$$4);
            et $$8 = amy.a($$0);
            if ($$6.size() == 1) {
                $$0.a(() -> wz.a("commands.function.scheduled.single", wz.a(((ig)$$6.iterator().next()).a())), true);
            } else {
                $$0.a(() -> wz.a("commands.function.scheduled.multiple", xc.b($$6.stream().map(ig::a).toList(), wz::a)), true);
            }
            amy.a($$6, $$7, $$0, $$8, $$3, e, $$2);
        }

        @Override
        public /* synthetic */ void b(ev ev2, ContextChain contextChain, hn hn2, ht ht2) throws CommandSyntaxException {
            this.a((et)ev2, (ContextChain<et>)contextChain, hn2, (ht<et>)ht2);
        }
    }
}

