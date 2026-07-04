/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 */
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;

public abstract class bpu
implements bpz {
    private static final Codec<Either<Float, bpu>> a = Codec.either((Codec)Codec.FLOAT, (Codec)lt.J.r().dispatch(bpu::c, bpv::codec));
    public static final Codec<bpu> c = a.xmap($$02 -> (bpu)$$02.map(bps::a, $$0 -> $$0), $$0 -> $$0.c() == bpv.a ? Either.left((Object)Float.valueOf(((bps)$$0).d())) : Either.right((Object)$$0));

    public static Codec<bpu> a(float $$0, float $$1) {
        return c.validate($$2 -> {
            if ($$2.a() < $$0) {
                return DataResult.error(() -> "Value provider too low: " + $$0 + " [" + $$2.a() + "-" + $$2.b() + "]");
            }
            if ($$2.b() > $$1) {
                return DataResult.error(() -> "Value provider too high: " + $$1 + " [" + $$2.a() + "-" + $$2.b() + "]");
            }
            return DataResult.success((Object)$$2);
        });
    }

    public abstract float a();

    public abstract float b();

    public abstract bpv<?> c();
}

