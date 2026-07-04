/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.ints.IntComparators
 *  it.unimi.dsi.fastutil.ints.IntList
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntComparators;
import it.unimi.dsi.fastutil.ints.IntList;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public final class cyw
implements Predicate<cuq> {
    public static final cyw a = new cyw(Stream.empty());
    public static final yx<wk, cyw> b = cuq.k.a($$0 -> cyw.b($$0.stream().map(a::new)), $$0 -> Arrays.asList($$0.a()));
    private final c[] e;
    @Nullable
    private cuq[] f;
    @Nullable
    private IntList g;
    public static final Codec<cyw> c = cyw.a(true);
    public static final Codec<cyw> d = cyw.a(false);

    private cyw(Stream<? extends c> $$0) {
        this.e = (c[])$$0.toArray(c[]::new);
    }

    private cyw(c[] $$0) {
        this.e = $$0;
    }

    public cuq[] a() {
        if (this.f == null) {
            this.f = (cuq[])Arrays.stream(this.e).flatMap($$0 -> $$0.a().stream()).distinct().toArray(cuq[]::new);
        }
        return this.f;
    }

    public boolean a(@Nullable cuq $$0) {
        if ($$0 == null) {
            return false;
        }
        if (this.c()) {
            return $$0.e();
        }
        for (cuq $$1 : this.a()) {
            if (!$$1.a($$0.g())) continue;
            return true;
        }
        return false;
    }

    public IntList b() {
        if (this.g == null) {
            cuq[] $$0 = this.a();
            this.g = new IntArrayList($$0.length);
            for (cuq $$1 : $$0) {
                this.g.add(cnb.c($$1));
            }
            this.g.sort(IntComparators.NATURAL_COMPARATOR);
        }
        return this.g;
    }

    public boolean c() {
        return this.e.length == 0;
    }

    public boolean equals(Object $$0) {
        if ($$0 instanceof cyw) {
            cyw $$1 = (cyw)$$0;
            return Arrays.equals(this.e, $$1.e);
        }
        return false;
    }

    private static cyw b(Stream<? extends c> $$0) {
        cyw $$1 = new cyw($$0);
        return $$1.c() ? a : $$1;
    }

    public static cyw d() {
        return a;
    }

    public static cyw a(dcv ... $$0) {
        return cyw.a(Arrays.stream($$0).map(cuq::new));
    }

    public static cyw a(cuq ... $$0) {
        return cyw.a(Arrays.stream($$0));
    }

    public static cyw a(Stream<cuq> $$02) {
        return cyw.b($$02.filter($$0 -> !$$0.e()).map(a::new));
    }

    public static cyw a(awu<cul> $$0) {
        return cyw.b(Stream.of(new b($$0)));
    }

    private static Codec<cyw> a(boolean $$0) {
        Codec $$12 = Codec.list(cyw$c.a).comapFlatMap($$1 -> {
            if (!$$0 && $$1.size() < 1) {
                return DataResult.error(() -> "Item array cannot be empty, at least one item must be defined");
            }
            return DataResult.success((Object)$$1.toArray(new c[0]));
        }, List::of);
        return Codec.either((Codec)$$12, cyw$c.a).flatComapMap($$02 -> (cyw)$$02.map(cyw::new, $$0 -> new cyw(new c[]{$$0})), $$1 -> {
            if ($$1.e.length == 1) {
                return DataResult.success((Object)Either.right((Object)$$1.e[0]));
            }
            if ($$1.e.length == 0 && !$$0) {
                return DataResult.error(() -> "Item array cannot be empty, at least one item must be defined");
            }
            return DataResult.success((Object)Either.left((Object)$$1.e));
        });
    }

    @Override
    public /* synthetic */ boolean test(@Nullable Object object) {
        return this.a((cuq)object);
    }

    static interface c {
        public static final Codec<c> a = Codec.xor(cyw$a.c, cyw$b.c).xmap($$02 -> (c)$$02.map($$0 -> $$0, $$0 -> $$0), $$0 -> {
            if ($$0 instanceof b) {
                b $$1 = (b)$$0;
                return Either.right((Object)$$1);
            }
            if ($$0 instanceof a) {
                a $$2 = (a)$$0;
                return Either.left((Object)$$2);
            }
            throw new UnsupportedOperationException("This is neither an item value nor a tag value.");
        });

        public Collection<cuq> a();
    }

    record b(awu<cul> b) implements c
    {
        static final Codec<b> c = RecordCodecBuilder.create($$02 -> $$02.group((App)awu.a(lu.K).fieldOf("tag").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, b::new));

        @Override
        public boolean equals(Object $$0) {
            if ($$0 instanceof b) {
                b $$1 = (b)$$0;
                return $$1.b.b().equals(this.b.b());
            }
            return false;
        }

        @Override
        public Collection<cuq> a() {
            ArrayList $$0 = Lists.newArrayList();
            for (jm<cul> $$1 : lt.g.c(this.b)) {
                $$0.add(new cuq($$1));
            }
            return $$0;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "tag", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "tag", "b"}, this);
        }
    }

    record a(cuq b) implements c
    {
        static final Codec<a> c = RecordCodecBuilder.create($$02 -> $$02.group((App)cuq.g.fieldOf("item").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, a::new));

        @Override
        public boolean equals(Object $$0) {
            if ($$0 instanceof a) {
                a $$1 = (a)$$0;
                return $$1.b.g().equals(this.b.g()) && $$1.b.H() == this.b.H();
            }
            return false;
        }

        @Override
        public Collection<cuq> a() {
            return Collections.singleton(this.b);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "item", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "item", "b"}, this);
        }
    }
}

