/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
import com.google.common.collect.Maps;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

public class hk {
    private static final Map<String, b> i = Maps.newHashMap();
    public static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("argument.entity.options.unknown", $$0));
    public static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("argument.entity.options.inapplicable", $$0));
    public static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("argument.entity.options.distance.negative"));
    public static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("argument.entity.options.level.negative"));
    public static final SimpleCommandExceptionType e = new SimpleCommandExceptionType((Message)wz.c("argument.entity.options.limit.toosmall"));
    public static final DynamicCommandExceptionType f = new DynamicCommandExceptionType($$0 -> wz.b("argument.entity.options.sort.irreversible", $$0));
    public static final DynamicCommandExceptionType g = new DynamicCommandExceptionType($$0 -> wz.b("argument.entity.options.mode.invalid", $$0));
    public static final DynamicCommandExceptionType h = new DynamicCommandExceptionType($$0 -> wz.b("argument.entity.options.type.invalid", $$0));

    private static void a(String $$0, a $$1, Predicate<hj> $$2, wz $$3) {
        i.put($$0, new b($$1, $$2, $$3));
    }

    public static void a() {
        if (!i.isEmpty()) {
            return;
        }
        hk.a("name", $$0 -> {
            int $$1 = $$0.g().getCursor();
            boolean $$22 = $$0.e();
            String $$3 = $$0.g().readString();
            if ($$0.w() && !$$22) {
                $$0.g().setCursor($$1);
                throw b.createWithContext((ImmutableStringReader)$$0.g(), (Object)"name");
            }
            if ($$22) {
                $$0.c(true);
            } else {
                $$0.b(true);
            }
            $$0.a($$2 -> $$2.ah().getString().equals($$3) != $$22);
        }, $$0 -> !$$0.v(), wz.c("argument.entity.options.name.description"));
        hk.a("distance", $$0 -> {
            int $$1 = $$0.g().getCursor();
            dh.c $$2 = dh.c.a($$0.g());
            if ($$2.a().isPresent() && $$2.a().get() < 0.0 || $$2.b().isPresent() && $$2.b().get() < 0.0) {
                $$0.g().setCursor($$1);
                throw c.createWithContext((ImmutableStringReader)$$0.g());
            }
            $$0.a($$2);
            $$0.h();
        }, $$0 -> $$0.i().c(), wz.c("argument.entity.options.distance.description"));
        hk.a("level", $$0 -> {
            int $$1 = $$0.g().getCursor();
            dh.d $$2 = dh.d.a($$0.g());
            if ($$2.a().isPresent() && $$2.a().get() < 0 || $$2.b().isPresent() && $$2.b().get() < 0) {
                $$0.g().setCursor($$1);
                throw d.createWithContext((ImmutableStringReader)$$0.g());
            }
            $$0.a($$2);
            $$0.a(false);
        }, $$0 -> $$0.j().c(), wz.c("argument.entity.options.level.description"));
        hk.a("x", $$0 -> {
            $$0.h();
            $$0.a($$0.g().readDouble());
        }, $$0 -> $$0.m() == null, wz.c("argument.entity.options.x.description"));
        hk.a("y", $$0 -> {
            $$0.h();
            $$0.b($$0.g().readDouble());
        }, $$0 -> $$0.n() == null, wz.c("argument.entity.options.y.description"));
        hk.a("z", $$0 -> {
            $$0.h();
            $$0.c($$0.g().readDouble());
        }, $$0 -> $$0.o() == null, wz.c("argument.entity.options.z.description"));
        hk.a("dx", $$0 -> {
            $$0.h();
            $$0.d($$0.g().readDouble());
        }, $$0 -> $$0.p() == null, wz.c("argument.entity.options.dx.description"));
        hk.a("dy", $$0 -> {
            $$0.h();
            $$0.e($$0.g().readDouble());
        }, $$0 -> $$0.q() == null, wz.c("argument.entity.options.dy.description"));
        hk.a("dz", $$0 -> {
            $$0.h();
            $$0.f($$0.g().readDouble());
        }, $$0 -> $$0.r() == null, wz.c("argument.entity.options.dz.description"));
        hk.a("x_rotation", $$0 -> $$0.a(ek.a($$0.g(), true, ayo::g)), $$0 -> $$0.k() == ek.a, wz.c("argument.entity.options.x_rotation.description"));
        hk.a("y_rotation", $$0 -> $$0.b(ek.a($$0.g(), true, ayo::g)), $$0 -> $$0.l() == ek.a, wz.c("argument.entity.options.y_rotation.description"));
        hk.a("limit", $$0 -> {
            int $$1 = $$0.g().getCursor();
            int $$2 = $$0.g().readInt();
            if ($$2 < 1) {
                $$0.g().setCursor($$1);
                throw e.createWithContext((ImmutableStringReader)$$0.g());
            }
            $$0.a($$2);
            $$0.d(true);
        }, $$0 -> !$$0.u() && !$$0.x(), wz.c("argument.entity.options.limit.description"));
        hk.a("sort", $$02 -> {
            int $$12 = $$02.g().getCursor();
            String $$2 = $$02.g().readUnquotedString();
            $$02.a(($$0, $$1) -> ey.b(Arrays.asList("nearest", "furthest", "random", "arbitrary"), $$0));
            $$02.a(switch ($$2) {
                case "nearest" -> hj.k;
                case "furthest" -> hj.l;
                case "random" -> hj.m;
                case "arbitrary" -> hi.b;
                default -> {
                    $$02.g().setCursor($$12);
                    throw f.createWithContext((ImmutableStringReader)$$02.g(), (Object)$$2);
                }
            });
            $$02.e(true);
        }, $$0 -> !$$0.u() && !$$0.y(), wz.c("argument.entity.options.sort.description"));
        hk.a("gamemode", $$0 -> {
            $$0.a(($$1, $$2) -> {
                String $$3 = $$1.getRemaining().toLowerCase(Locale.ROOT);
                boolean $$4 = !$$0.A();
                boolean $$5 = true;
                if (!$$3.isEmpty()) {
                    if ($$3.charAt(0) == '!') {
                        $$4 = false;
                        $$3 = $$3.substring(1);
                    } else {
                        $$5 = false;
                    }
                }
                for (dct $$6 : dct.values()) {
                    if (!$$6.b().toLowerCase(Locale.ROOT).startsWith($$3)) continue;
                    if ($$5) {
                        $$1.suggest("!" + $$6.b());
                    }
                    if (!$$4) continue;
                    $$1.suggest($$6.b());
                }
                return $$1.buildFuture();
            });
            int $$12 = $$0.g().getCursor();
            boolean $$22 = $$0.e();
            if ($$0.A() && !$$22) {
                $$0.g().setCursor($$12);
                throw b.createWithContext((ImmutableStringReader)$$0.g(), (Object)"gamemode");
            }
            String $$3 = $$0.g().readUnquotedString();
            dct $$4 = dct.a($$3, null);
            if ($$4 == null) {
                $$0.g().setCursor($$12);
                throw g.createWithContext((ImmutableStringReader)$$0.g(), (Object)$$3);
            }
            $$0.a(false);
            $$0.a($$2 -> {
                if (!($$2 instanceof aqv)) {
                    return false;
                }
                dct $$3 = ((aqv)$$2).e.b();
                return $$22 ? $$3 != $$4 : $$3 == $$4;
            });
            if ($$22) {
                $$0.g(true);
            } else {
                $$0.f(true);
            }
        }, $$0 -> !$$0.z(), wz.c("argument.entity.options.gamemode.description"));
        hk.a("team", $$0 -> {
            boolean $$1 = $$0.e();
            String $$22 = $$0.g().readUnquotedString();
            $$0.a($$2 -> {
                if (!($$2 instanceof btn)) {
                    return false;
                }
                eyb $$3 = $$2.ck();
                String $$4 = $$3 == null ? "" : ((eyi)$$3).b();
                return $$4.equals($$22) != $$1;
            });
            if ($$1) {
                $$0.i(true);
            } else {
                $$0.h(true);
            }
        }, $$0 -> !$$0.B(), wz.c("argument.entity.options.team.description"));
        hk.a("type", $$0 -> {
            $$0.a(($$1, $$2) -> {
                ey.a(lt.f.f(), $$1, String.valueOf('!'));
                ey.a(lt.f.k().map(awu::b), $$1, "!#");
                if (!$$0.F()) {
                    ey.a(lt.f.f(), $$1);
                    ey.a(lt.f.k().map(awu::b), $$1, String.valueOf('#'));
                }
                return $$1.buildFuture();
            });
            int $$12 = $$0.g().getCursor();
            boolean $$22 = $$0.e();
            if ($$0.F() && !$$22) {
                $$0.g().setCursor($$12);
                throw b.createWithContext((ImmutableStringReader)$$0.g(), (Object)"type");
            }
            if ($$22) {
                $$0.D();
            }
            if ($$0.f()) {
                awu<bsx<?>> $$3 = awu.a(lu.z, akr.a($$0.g()));
                $$0.a($$2 -> $$2.am().a($$3) != $$22);
            } else {
                akr $$4 = akr.a($$0.g());
                bsx $$5 = (bsx)lt.f.b($$4).orElseThrow(() -> {
                    $$0.g().setCursor($$12);
                    return h.createWithContext((ImmutableStringReader)$$0.g(), (Object)$$4.toString());
                });
                if (Objects.equals(bsx.by, $$5) && !$$22) {
                    $$0.a(false);
                }
                $$0.a($$2 -> Objects.equals($$5, $$2.am()) != $$22);
                if (!$$22) {
                    $$0.a($$5);
                }
            }
        }, $$0 -> !$$0.E(), wz.c("argument.entity.options.type.description"));
        hk.a("tag", $$0 -> {
            boolean $$1 = $$0.e();
            String $$22 = $$0.g().readUnquotedString();
            $$0.a($$2 -> {
                if ("".equals($$22)) {
                    return $$2.ao().isEmpty() != $$1;
                }
                return $$2.ao().contains($$22) != $$1;
            });
        }, $$0 -> true, wz.c("argument.entity.options.tag.description"));
        hk.a("nbt", $$0 -> {
            boolean $$1 = $$0.e();
            ub $$22 = new uz($$0.g()).f();
            $$0.a($$2 -> {
                aqv $$4;
                cuq $$5;
                ub $$3 = $$2.f(new ub());
                if ($$2 instanceof aqv && !($$5 = ($$4 = (aqv)$$2).fY().f()).e()) {
                    $$3.a("SelectedItem", $$5.a($$4.dQ()));
                }
                return uq.a((uy)$$22, $$3, true) != $$1;
            });
        }, $$0 -> true, wz.c("argument.entity.options.nbt.description"));
        hk.a("scores", $$0 -> {
            StringReader $$12 = $$0.g();
            HashMap $$2 = Maps.newHashMap();
            $$12.expect('{');
            $$12.skipWhitespace();
            while ($$12.canRead() && $$12.peek() != '}') {
                $$12.skipWhitespace();
                String $$3 = $$12.readUnquotedString();
                $$12.skipWhitespace();
                $$12.expect('=');
                $$12.skipWhitespace();
                dh.d $$4 = dh.d.a($$12);
                $$2.put($$3, $$4);
                $$12.skipWhitespace();
                if (!$$12.canRead() || $$12.peek() != ',') continue;
                $$12.skip();
            }
            $$12.expect('}');
            if (!$$2.isEmpty()) {
                $$0.a($$1 -> {
                    alk $$2 = $$1.cO().aK();
                    for (Map.Entry $$3 : $$2.entrySet()) {
                        exy $$4 = $$2.a((String)$$3.getKey());
                        if ($$4 == null) {
                            return false;
                        }
                        eyc $$5 = $$2.d((eyf)$$1, $$4);
                        if ($$5 == null) {
                            return false;
                        }
                        if (((dh.d)$$3.getValue()).d($$5.a())) continue;
                        return false;
                    }
                    return true;
                });
            }
            $$0.j(true);
        }, $$0 -> !$$0.G(), wz.c("argument.entity.options.scores.description"));
        hk.a("advancements", $$0 -> {
            StringReader $$12 = $$0.g();
            HashMap $$2 = Maps.newHashMap();
            $$12.expect('{');
            $$12.skipWhitespace();
            while ($$12.canRead() && $$12.peek() != '}') {
                $$12.skipWhitespace();
                akr $$3 = akr.a($$12);
                $$12.skipWhitespace();
                $$12.expect('=');
                $$12.skipWhitespace();
                if ($$12.canRead() && $$12.peek() == '{') {
                    HashMap $$4 = Maps.newHashMap();
                    $$12.skipWhitespace();
                    $$12.expect('{');
                    $$12.skipWhitespace();
                    while ($$12.canRead() && $$12.peek() != '}') {
                        $$12.skipWhitespace();
                        String $$5 = $$12.readUnquotedString();
                        $$12.skipWhitespace();
                        $$12.expect('=');
                        $$12.skipWhitespace();
                        boolean $$6 = $$12.readBoolean();
                        $$4.put($$5, $$1 -> $$1.a() == $$6);
                        $$12.skipWhitespace();
                        if (!$$12.canRead() || $$12.peek() != ',') continue;
                        $$12.skip();
                    }
                    $$12.skipWhitespace();
                    $$12.expect('}');
                    $$12.skipWhitespace();
                    $$2.put($$3, $$1 -> {
                        for (Map.Entry $$2 : $$4.entrySet()) {
                            ap $$3 = $$1.c((String)$$2.getKey());
                            if ($$3 != null && ((Predicate)$$2.getValue()).test($$3)) continue;
                            return false;
                        }
                        return true;
                    });
                } else {
                    boolean $$7 = $$12.readBoolean();
                    $$2.put($$3, $$1 -> $$1.a() == $$7);
                }
                $$12.skipWhitespace();
                if (!$$12.canRead() || $$12.peek() != ',') continue;
                $$12.skip();
            }
            $$12.expect('}');
            if (!$$2.isEmpty()) {
                $$0.a($$1 -> {
                    void $$3;
                    if (!($$1 instanceof aqv)) {
                        return false;
                    }
                    aqv $$2 = (aqv)$$1;
                    akz $$4 = $$3.R();
                    ale $$5 = $$3.cO().aE();
                    for (Map.Entry $$6 : $$2.entrySet()) {
                        ag $$7 = $$5.a((akr)$$6.getKey());
                        if ($$7 != null && ((Predicate)$$6.getValue()).test($$4.b($$7))) continue;
                        return false;
                    }
                    return true;
                });
                $$0.a(false);
            }
            $$0.k(true);
        }, $$0 -> !$$0.H(), wz.c("argument.entity.options.advancements.description"));
        hk.a("predicate", $$0 -> {
            boolean $$1 = $$0.e();
            akq<evc> $$22 = akq.a(lu.be, akr.a($$0.g()));
            $$0.a($$2 -> {
                if (!($$2.dO() instanceof aqu)) {
                    return false;
                }
                aqu $$3 = (aqu)$$2.dO();
                Optional<evc> $$4 = $$3.o().be().b().a(lu.be, $$22).map(jm::a);
                if ($$4.isEmpty()) {
                    return false;
                }
                eru $$5 = new eru.a($$3).a(eun.a, $$2).a(eun.f, $$2.dm()).a(eum.e);
                err $$6 = new err.a($$5).a(Optional.empty());
                $$6.b(err.a($$4.get()));
                return $$1 ^ $$4.get().test($$6);
            });
        }, $$0 -> true, wz.c("argument.entity.options.predicate.description"));
    }

    public static a a(hj $$0, String $$1, int $$2) throws CommandSyntaxException {
        b $$3 = i.get($$1);
        if ($$3 != null) {
            if ($$3.b.test($$0)) {
                return $$3.a;
            }
            throw b.createWithContext((ImmutableStringReader)$$0.g(), (Object)$$1);
        }
        $$0.g().setCursor($$2);
        throw a.createWithContext((ImmutableStringReader)$$0.g(), (Object)$$1);
    }

    public static void a(hj $$0, SuggestionsBuilder $$1) {
        String $$2 = $$1.getRemaining().toLowerCase(Locale.ROOT);
        for (Map.Entry<String, b> $$3 : i.entrySet()) {
            if (!$$3.getValue().b.test($$0) || !$$3.getKey().toLowerCase(Locale.ROOT).startsWith($$2)) continue;
            $$1.suggest($$3.getKey() + "=", (Message)$$3.getValue().c);
        }
    }

    static final class b
    extends Record {
        final a a;
        final Predicate<hj> b;
        final wz c;

        b(a $$0, Predicate<hj> $$1, wz $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "modifier;canUse;description", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "modifier;canUse;description", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "modifier;canUse;description", "a", "b", "c"}, this, $$0);
        }

        public a a() {
            return this.a;
        }

        public Predicate<hj> b() {
            return this.b;
        }

        public wz c() {
            return this.c;
        }
    }

    public static interface a {
        public void handle(hj var1) throws CommandSyntaxException;
    }
}

