/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Set;
import javax.annotation.Nullable;

public class evo
implements evq {
    private static final String d = "block_entity";
    private static final a e = new a(){

        @Override
        public uy a(err $$0) {
            dqh $$1 = $$0.c(eun.h);
            return $$1 != null ? $$1.b($$1.i().H_()) : null;
        }

        @Override
        public String a() {
            return evo.d;
        }

        @Override
        public Set<euk<?>> b() {
            return ImmutableSet.of(eun.h);
        }
    };
    public static final evo a = new evo(e);
    private static final Codec<a> f = Codec.STRING.xmap($$0 -> {
        if ($$0.equals(d)) {
            return e;
        }
        err.b $$1 = err.b.a($$0);
        return evo.b($$1);
    }, a::a);
    public static final MapCodec<evo> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)f.fieldOf("target").forGetter($$0 -> $$0.g)).apply((Applicative)$$02, evo::new));
    public static final Codec<evo> c = f.xmap(evo::new, $$0 -> $$0.g);
    private final a g;

    private static a b(final err.b $$0) {
        return new a(){

            @Override
            @Nullable
            public uy a(err $$02) {
                bsr $$1 = $$02.c($$0.a());
                return $$1 != null ? dk.b($$1) : null;
            }

            @Override
            public String a() {
                return $$0.name();
            }

            @Override
            public Set<euk<?>> b() {
                return ImmutableSet.of($$0.a());
            }
        };
    }

    private evo(a $$0) {
        this.g = $$0;
    }

    @Override
    public evp a() {
        return evr.c;
    }

    @Override
    @Nullable
    public uy a(err $$0) {
        return this.g.a($$0);
    }

    @Override
    public Set<euk<?>> b() {
        return this.g.b();
    }

    public static evq a(err.b $$0) {
        return new evo(evo.b($$0));
    }

    static interface a {
        @Nullable
        public uy a(err var1);

        public String a();

        public Set<euk<?>> b();
    }
}

