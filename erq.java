/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.ImmutableSet$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.Function;
import javax.annotation.Nullable;

public class erq {
    private static final Codec<erq> b = RecordCodecBuilder.create($$02 -> $$02.group((App)evz.a.optionalFieldOf("min").forGetter($$0 -> Optional.ofNullable($$0.c)), (App)evz.a.optionalFieldOf("max").forGetter($$0 -> Optional.ofNullable($$0.d))).apply((Applicative)$$02, erq::new));
    public static final Codec<erq> a = Codec.either((Codec)Codec.INT, b).xmap($$0 -> (erq)$$0.map(erq::a, Function.identity()), $$0 -> {
        OptionalInt $$1 = $$0.b();
        if ($$1.isPresent()) {
            return Either.left((Object)$$1.getAsInt());
        }
        return Either.right((Object)$$0);
    });
    @Nullable
    private final evy c;
    @Nullable
    private final evy d;
    private final b e;
    private final a f;

    public Set<euk<?>> a() {
        ImmutableSet.Builder $$0 = ImmutableSet.builder();
        if (this.c != null) {
            $$0.addAll(this.c.a());
        }
        if (this.d != null) {
            $$0.addAll(this.d.a());
        }
        return $$0.build();
    }

    private erq(Optional<evy> $$0, Optional<evy> $$1) {
        this((evy)$$0.orElse(null), (evy)$$1.orElse(null));
    }

    private erq(@Nullable evy $$02, @Nullable evy $$12) {
        this.c = $$02;
        this.d = $$12;
        if ($$02 == null) {
            if ($$12 == null) {
                this.e = ($$0, $$1) -> $$1;
                this.f = ($$0, $$1) -> true;
            } else {
                this.e = ($$1, $$2) -> Math.min($$12.a($$1), $$2);
                this.f = ($$1, $$2) -> $$2 <= $$12.a($$1);
            }
        } else if ($$12 == null) {
            this.e = ($$1, $$2) -> Math.max($$02.a($$1), $$2);
            this.f = ($$1, $$2) -> $$2 >= $$02.a($$1);
        } else {
            this.e = ($$2, $$3) -> ayo.a($$3, $$02.a($$2), $$12.a($$2));
            this.f = ($$2, $$3) -> $$3 >= $$02.a($$2) && $$3 <= $$12.a($$2);
        }
    }

    public static erq a(int $$0) {
        evv $$1 = evv.a($$0);
        return new erq(Optional.of($$1), Optional.of($$1));
    }

    public static erq a(int $$0, int $$1) {
        return new erq(Optional.of(evv.a($$0)), Optional.of(evv.a($$1)));
    }

    public static erq b(int $$0) {
        return new erq(Optional.of(evv.a($$0)), Optional.empty());
    }

    public static erq c(int $$0) {
        return new erq(Optional.empty(), Optional.of(evv.a($$0)));
    }

    public int a(err $$0, int $$1) {
        return this.e.apply($$0, $$1);
    }

    public boolean b(err $$0, int $$1) {
        return this.f.test($$0, $$1);
    }

    private OptionalInt b() {
        evv $$0;
        evy evy2;
        if (Objects.equals(this.c, this.d) && (evy2 = this.c) instanceof evv && Math.floor(($$0 = (evv)evy2).c()) == (double)$$0.c()) {
            return OptionalInt.of((int)$$0.c());
        }
        return OptionalInt.empty();
    }

    @FunctionalInterface
    static interface b {
        public int apply(err var1, int var2);
    }

    @FunctionalInterface
    static interface a {
        public boolean test(err var1, int var2);
    }
}

