/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class etk
extends ete {
    public static final MapCodec<etk> a = RecordCodecBuilder.mapCodec($$02 -> etk.a($$02).and($$02.group((App)etk$b.a.listOf().fieldOf("modifiers").forGetter($$0 -> $$0.b), (App)Codec.BOOL.optionalFieldOf("replace", (Object)true).forGetter($$0 -> $$0.c))).apply((Applicative)$$02, etk::new));
    private final List<b> b;
    private final boolean c;

    etk(List<evc> $$0, List<b> $$1, boolean $$2) {
        super($$0);
        this.b = List.copyOf($$1);
        this.c = $$2;
    }

    public etg<etk> b() {
        return eth.o;
    }

    @Override
    public Set<euk<?>> a() {
        return (Set)this.b.stream().flatMap($$0 -> $$0.e.a().stream()).collect(ImmutableSet.toImmutableSet());
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        if (this.c) {
            $$0.b(kq.n, this.a($$1, cxn.a));
        } else {
            $$0.a(kq.n, cxn.a, $$2 -> {
                if ($$2.b().isEmpty()) {
                    return this.a($$1, $$0.g().j());
                }
                return this.a($$1, (cxn)$$2);
            });
        }
        return $$0;
    }

    private cxn a(err $$0, cxn $$1) {
        ayw $$2 = $$0.b();
        for (b $$3 : this.b) {
            bsz $$4 = ad.a($$3.f, $$2);
            $$1 = $$1.a($$3.c, new buu($$3.b, $$3.e.b($$0), $$3.d), $$4);
        }
        return $$1;
    }

    public static c a(akr $$0, jm<bur> $$1, buu.a $$2, evy $$3) {
        return new c($$0, $$1, $$2, $$3);
    }

    public static a c() {
        return new a();
    }

    static final class b
    extends Record {
        final akr b;
        final jm<bur> c;
        final buu.a d;
        final evy e;
        final List<bsz> f;
        private static final Codec<List<bsz>> g = axw.a(Codec.either(bsz.l, (Codec)bsz.l.listOf()).xmap($$0 -> (List)$$0.map(List::of, Function.identity()), $$0 -> $$0.size() == 1 ? Either.left((Object)((bsz)$$0.getFirst())) : Either.right((Object)$$0)));
        public static final Codec<b> a = RecordCodecBuilder.create($$0 -> $$0.group((App)akr.a.fieldOf("id").forGetter(b::a), (App)bur.a.fieldOf("attribute").forGetter(b::b), (App)buu.a.f.fieldOf("operation").forGetter(b::c), (App)evz.a.fieldOf("amount").forGetter(b::d), (App)g.fieldOf("slot").forGetter(b::e)).apply((Applicative)$$0, b::new));

        b(akr $$0, jm<bur> $$1, buu.a $$2, evy $$3, List<bsz> $$4) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
            this.f = $$4;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "id;attribute;operation;amount;slots", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "id;attribute;operation;amount;slots", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "id;attribute;operation;amount;slots", "b", "c", "d", "e", "f"}, this, $$0);
        }

        public akr a() {
            return this.b;
        }

        public jm<bur> b() {
            return this.c;
        }

        public buu.a c() {
            return this.d;
        }

        public evy d() {
            return this.e;
        }

        public List<bsz> e() {
            return this.f;
        }
    }

    public static class c {
        private final akr a;
        private final jm<bur> b;
        private final buu.a c;
        private final evy d;
        private final Set<bsz> e = EnumSet.noneOf(bsz.class);

        public c(akr $$0, jm<bur> $$1, buu.a $$2, evy $$3) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
        }

        public c a(bsz $$0) {
            this.e.add($$0);
            return this;
        }

        public b a() {
            return new b(this.a, this.b, this.c, this.d, List.copyOf(this.e));
        }
    }

    public static class a
    extends ete.a<a> {
        private final boolean a;
        private final List<b> b = Lists.newArrayList();

        public a(boolean $$0) {
            this.a = $$0;
        }

        public a() {
            this(false);
        }

        protected a a() {
            return this;
        }

        public a a(c $$0) {
            this.b.add($$0.a());
            return this;
        }

        @Override
        public etf b() {
            return new etk(this.g(), this.b, this.a);
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

