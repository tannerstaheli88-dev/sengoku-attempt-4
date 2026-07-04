/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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

public class aly {
    private static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> (wz)$$0);
    private static final Dynamic2CommandExceptionType b = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.advancement.criterionNotFound", $$0, $$1));
    private static final SuggestionProvider<et> c = ($$0, $$1) -> {
        Collection<ag> $$2 = ((et)$$0.getSource()).l().aE().b();
        return ey.a($$2.stream().map(ag::a), $$1);
    };

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("advancement").requires($$0 -> $$0.c(2))).then(eu.a("grant").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("targets", fg.d()).then(eu.a("only").then(((RequiredArgumentBuilder)eu.a("advancement", fu.a()).suggests(c).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.a, aly.a((CommandContext<et>)$$0, fu.a((CommandContext<et>)$$0, "advancement"), aly$b.a)))).then(eu.a("criterion", StringArgumentType.greedyString()).suggests(($$0, $$1) -> ey.b(fu.a((CommandContext<et>)$$0, "advancement").b().e().keySet(), $$1)).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.a, fu.a((CommandContext<et>)$$0, "advancement"), StringArgumentType.getString((CommandContext)$$0, (String)"criterion"))))))).then(eu.a("from").then(eu.a("advancement", fu.a()).suggests(c).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.a, aly.a((CommandContext<et>)$$0, fu.a((CommandContext<et>)$$0, "advancement"), aly$b.c)))))).then(eu.a("until").then(eu.a("advancement", fu.a()).suggests(c).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.a, aly.a((CommandContext<et>)$$0, fu.a((CommandContext<et>)$$0, "advancement"), aly$b.d)))))).then(eu.a("through").then(eu.a("advancement", fu.a()).suggests(c).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.a, aly.a((CommandContext<et>)$$0, fu.a((CommandContext<et>)$$0, "advancement"), aly$b.b)))))).then(eu.a("everything").executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.a, ((et)$$0.getSource()).l().aE().b())))))).then(eu.a("revoke").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("targets", fg.d()).then(eu.a("only").then(((RequiredArgumentBuilder)eu.a("advancement", fu.a()).suggests(c).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.b, aly.a((CommandContext<et>)$$0, fu.a((CommandContext<et>)$$0, "advancement"), aly$b.a)))).then(eu.a("criterion", StringArgumentType.greedyString()).suggests(($$0, $$1) -> ey.b(fu.a((CommandContext<et>)$$0, "advancement").b().e().keySet(), $$1)).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.b, fu.a((CommandContext<et>)$$0, "advancement"), StringArgumentType.getString((CommandContext)$$0, (String)"criterion"))))))).then(eu.a("from").then(eu.a("advancement", fu.a()).suggests(c).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.b, aly.a((CommandContext<et>)$$0, fu.a((CommandContext<et>)$$0, "advancement"), aly$b.c)))))).then(eu.a("until").then(eu.a("advancement", fu.a()).suggests(c).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.b, aly.a((CommandContext<et>)$$0, fu.a((CommandContext<et>)$$0, "advancement"), aly$b.d)))))).then(eu.a("through").then(eu.a("advancement", fu.a()).suggests(c).executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.b, aly.a((CommandContext<et>)$$0, fu.a((CommandContext<et>)$$0, "advancement"), aly$b.b)))))).then(eu.a("everything").executes($$0 -> aly.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), aly$a.b, ((et)$$0.getSource()).l().aE().b()))))));
    }

    private static int a(et $$0, Collection<aqv> $$1, a $$2, Collection<ag> $$3) throws CommandSyntaxException {
        int $$4 = 0;
        for (aqv $$5 : $$1) {
            $$4 += $$2.a($$5, $$3);
        }
        if ($$4 == 0) {
            if ($$3.size() == 1) {
                if ($$1.size() == 1) {
                    throw a.create((Object)wz.a($$2.a() + ".one.to.one.failure", af.a($$3.iterator().next()), $$1.iterator().next().S_()));
                }
                throw a.create((Object)wz.a($$2.a() + ".one.to.many.failure", af.a($$3.iterator().next()), $$1.size()));
            }
            if ($$1.size() == 1) {
                throw a.create((Object)wz.a($$2.a() + ".many.to.one.failure", $$3.size(), $$1.iterator().next().S_()));
            }
            throw a.create((Object)wz.a($$2.a() + ".many.to.many.failure", $$3.size(), $$1.size()));
        }
        if ($$3.size() == 1) {
            if ($$1.size() == 1) {
                $$0.a(() -> wz.a($$2.a() + ".one.to.one.success", af.a((ag)$$3.iterator().next()), ((aqv)$$1.iterator().next()).S_()), true);
            } else {
                $$0.a(() -> wz.a($$2.a() + ".one.to.many.success", af.a((ag)$$3.iterator().next()), $$1.size()), true);
            }
        } else if ($$1.size() == 1) {
            $$0.a(() -> wz.a($$2.a() + ".many.to.one.success", $$3.size(), ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a($$2.a() + ".many.to.many.success", $$3.size(), $$1.size()), true);
        }
        return $$4;
    }

    private static int a(et $$0, Collection<aqv> $$1, a $$2, ag $$3, String $$4) throws CommandSyntaxException {
        int $$5 = 0;
        af $$6 = $$3.b();
        if (!$$6.e().containsKey($$4)) {
            throw b.create((Object)af.a($$3), (Object)$$4);
        }
        for (aqv $$7 : $$1) {
            if (!$$2.a($$7, $$3, $$4)) continue;
            ++$$5;
        }
        if ($$5 == 0) {
            if ($$1.size() == 1) {
                throw a.create((Object)wz.a($$2.a() + ".criterion.to.one.failure", new Object[]{$$4, af.a($$3), $$1.iterator().next().S_()}));
            }
            throw a.create((Object)wz.a($$2.a() + ".criterion.to.many.failure", new Object[]{$$4, af.a($$3), $$1.size()}));
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a($$2.a() + ".criterion.to.one.success", new Object[]{$$4, af.a($$3), ((aqv)$$1.iterator().next()).S_()}), true);
        } else {
            $$0.a(() -> wz.a($$2.a() + ".criterion.to.many.success", new Object[]{$$4, af.a($$3), $$1.size()}), true);
        }
        return $$5;
    }

    private static List<ag> a(CommandContext<et> $$0, ag $$1, b $$2) {
        al $$3 = ((et)$$0.getSource()).l().aE().a();
        ah $$4 = $$3.a($$1);
        if ($$4 == null) {
            return List.of($$1);
        }
        ArrayList<ag> $$5 = new ArrayList<ag>();
        if ($$2.f) {
            for (ah $$6 = $$4.c(); $$6 != null; $$6 = $$6.c()) {
                $$5.add($$6.b());
            }
        }
        $$5.add($$1);
        if ($$2.g) {
            aly.a($$4, $$5);
        }
        return $$5;
    }

    private static void a(ah $$0, List<ag> $$1) {
        for (ah $$2 : $$0.e()) {
            $$1.add($$2.b());
            aly.a($$2, $$1);
        }
    }

    static abstract sealed class a
    extends Enum<a> {
        public static final /* enum */ a a = new a("grant"){

            @Override
            protected boolean a(aqv $$0, ag $$1) {
                ai $$2 = $$0.R().b($$1);
                if ($$2.a()) {
                    return false;
                }
                for (String $$3 : $$2.e()) {
                    $$0.R().a($$1, $$3);
                }
                return true;
            }

            @Override
            protected boolean a(aqv $$0, ag $$1, String $$2) {
                return $$0.R().a($$1, $$2);
            }
        };
        public static final /* enum */ a b = new a("revoke"){

            @Override
            protected boolean a(aqv $$0, ag $$1) {
                ai $$2 = $$0.R().b($$1);
                if (!$$2.b()) {
                    return false;
                }
                for (String $$3 : $$2.f()) {
                    $$0.R().b($$1, $$3);
                }
                return true;
            }

            @Override
            protected boolean a(aqv $$0, ag $$1, String $$2) {
                return $$0.R().b($$1, $$2);
            }
        };
        private final String c;
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        a(String $$0) {
            this.c = "commands.advancement." + $$0;
        }

        public int a(aqv $$0, Iterable<ag> $$1) {
            int $$2 = 0;
            for (ag $$3 : $$1) {
                if (!this.a($$0, $$3)) continue;
                ++$$2;
            }
            return $$2;
        }

        protected abstract boolean a(aqv var1, ag var2);

        protected abstract boolean a(aqv var1, ag var2, String var3);

        protected String a() {
            return this.c;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b};
        }

        static {
            d = aly$a.b();
        }
    }

    static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b(false, false);
        public static final /* enum */ b b = new b(true, true);
        public static final /* enum */ b c = new b(false, true);
        public static final /* enum */ b d = new b(true, false);
        public static final /* enum */ b e = new b(true, true);
        final boolean f;
        final boolean g;
        private static final /* synthetic */ b[] h;

        public static b[] values() {
            return (b[])h.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(boolean $$0, boolean $$1) {
            this.f = $$0;
            this.g = $$1;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, e};
        }

        static {
            h = aly$b.a();
        }
    }
}

