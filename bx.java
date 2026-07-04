/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.function.Function;
import javax.annotation.Nullable;

public class bx {
    public static final MapCodec<dd> a = bx.a("lightning", dd.b);
    public static final MapCodec<cb> b = bx.a("fishing_hook", cb.c);
    public static final MapCodec<dp> c = bx.a("player", dp.c);
    public static final MapCodec<dy> d = bx.a("slime", dy.b);
    public static final MapCodec<dr> e = bx.a("raider", dr.b);
    public static final b<cgq.d> f = bx.a("axolotl", bx$b.a(cgq.d.f, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cgq) {
            cgq $$1 = (cgq)$$0;
            optional = Optional.of($$1.gk());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<cov.b> g = bx.a("boat", bx$b.a(cov.b.j, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cov) {
            cov $$1 = (cov)$$0;
            optional = Optional.of($$1.x());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<cfo.v> h = bx.a("fox", bx$b.a(cfo.v.c, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cfo) {
            cfo $$1 = (cfo)$$0;
            optional = Optional.of($$1.t());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<cfr.a> i = bx.a("mooshroom", bx$b.a(cfr.a.c, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cfr) {
            cfr $$1 = (cfr)$$0;
            optional = Optional.of($$1.t());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<cfy.g> j = bx.a("rabbit", bx$b.a(cfy.g.h, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cfy) {
            cfy $$1 = (cfy)$$0;
            optional = Optional.of($$1.gk());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<chr> k = bx.a("horse", bx$b.a(chr.h, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof chk) {
            chk $$1 = (chk)$$0;
            optional = Optional.of($$1.s());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<chl.d> l = bx.a("llama", bx$b.a(chl.d.e, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof chl) {
            chl $$1 = (chl)$$0;
            optional = Optional.of($$1.gv());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<cmp> m = bx.a("villager", bx$b.a(lt.w.r(), (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cmm) {
            cmm $$1 = (cmm)((Object)$$0);
            optional = Optional.of($$1.a());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<cfu.b> n = bx.a("parrot", bx$b.a(cfu.b.f, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cfu) {
            cfu $$1 = (cfu)$$0;
            optional = Optional.of($$1.gw());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final b<cge.b> o = bx.a("tropical_fish", bx$b.a(cge.b.m, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cge) {
            cge $$1 = (cge)$$0;
            optional = Optional.of($$1.gv());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final a<cjd> p = bx.a("painting", bx$a.a(lu.X, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cjc) {
            cjc $$1 = (cjc)$$0;
            optional = Optional.of($$1.v());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final a<cfi> q = bx.a("cat", bx$a.a(lu.l, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cfh) {
            cfh $$1 = (cfh)$$0;
            optional = Optional.of($$1.gv());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final a<cfp> r = bx.a("frog", bx$a.a(lu.F, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cgy) {
            cgy $$1 = (cgy)$$0;
            optional = Optional.of($$1.x());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));
    public static final a<cgi> s = bx.a("wolf", bx$a.a(lu.m, (bsr $$0) -> {
        Optional<Object> optional;
        if ($$0 instanceof cgh) {
            cgh $$1 = (cgh)$$0;
            optional = Optional.of($$1.gv());
        } else {
            optional = Optional.empty();
        }
        return optional;
    }));

    private static <T extends bw> MapCodec<T> a(String $$0, MapCodec<T> $$1) {
        return jz.a(lt.ar, $$0, $$1);
    }

    private static <V> b<V> a(String $$0, b<V> $$1) {
        jz.a(lt.ar, $$0, $$1.a);
        return $$1;
    }

    private static <V> a<V> a(String $$0, a<V> $$1) {
        jz.a(lt.ar, $$0, $$1.a);
        return $$1;
    }

    public static MapCodec<? extends bw> a(jz<MapCodec<? extends bw>> $$0) {
        return a;
    }

    public static bw a(jm<cfi> $$0) {
        return q.a(jq.a($$0));
    }

    public static bw b(jm<cfp> $$0) {
        return r.a(jq.a($$0));
    }

    public static bw a(jq<cgi> $$0) {
        return s.a($$0);
    }

    public static class b<V> {
        final MapCodec<a> a;
        final Function<bsr, Optional<V>> b;

        public static <V> b<V> a(jz<V> $$0, Function<bsr, Optional<V>> $$1) {
            return new b<V>($$0.r(), $$1);
        }

        public static <V> b<V> a(Codec<V> $$0, Function<bsr, Optional<V>> $$1) {
            return new b<V>($$0, $$1);
        }

        public b(Codec<V> $$0, Function<bsr, Optional<V>> $$12) {
            this.b = $$12;
            this.a = RecordCodecBuilder.mapCodec($$1 -> $$1.group((App)$$0.fieldOf("variant").forGetter($$0 -> $$0.c)).apply((Applicative)$$1, $$0 -> new a($$0)));
        }

        public bw a(V $$0) {
            return new a($$0);
        }

        class a
        implements bw {
            final V c;

            a(V $$0) {
                this.c = $$0;
            }

            public MapCodec<a> a() {
                return b.this.a;
            }

            @Override
            public boolean a(bsr $$0, aqu $$1, @Nullable exc $$2) {
                return b.this.b.apply($$0).filter(this.c::equals).isPresent();
            }
        }
    }

    public static class bx$a<V> {
        final MapCodec<a> a;
        final Function<bsr, Optional<jm<V>>> b;

        public static <V> bx$a<V> a(akq<? extends jz<V>> $$0, Function<bsr, Optional<jm<V>>> $$1) {
            return new bx$a<V>($$0, $$1);
        }

        public bx$a(akq<? extends jz<V>> $$0, Function<bsr, Optional<jm<V>>> $$12) {
            this.b = $$12;
            this.a = RecordCodecBuilder.mapCodec($$1 -> $$1.group((App)kb.a($$0).fieldOf("variant").forGetter($$0 -> $$0.c)).apply((Applicative)$$1, $$0 -> new a($$0)));
        }

        public bw a(jq<V> $$0) {
            return new a($$0);
        }

        class a
        implements bw {
            final jq<V> c;

            a(jq<V> $$0) {
                this.c = $$0;
            }

            public MapCodec<a> a() {
                return a.this.a;
            }

            @Override
            public boolean a(bsr $$0, aqu $$1, @Nullable exc $$2) {
                return a.this.b.apply($$0).filter(this.c::a).isPresent();
            }
        }
    }
}

