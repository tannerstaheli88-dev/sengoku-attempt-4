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

public abstract class bpw {
    private static final Codec<Either<Integer, bpw>> a = Codec.either((Codec)Codec.INT, (Codec)lt.K.r().dispatch(bpw::c, bpx::codec));
    public static final Codec<bpw> c = a.xmap($$02 -> (bpw)$$02.map(bpt::a, $$0 -> $$0), $$0 -> $$0.c() == bpx.a ? Either.left((Object)((bpt)$$0).d()) : Either.right((Object)$$0));
    public static final Codec<bpw> d = bpw.b(0, Integer.MAX_VALUE);
    public static final Codec<bpw> e = bpw.b(1, Integer.MAX_VALUE);

    public static Codec<bpw> b(int $$0, int $$1) {
        return bpw.a($$0, $$1, c);
    }

    public static <T extends bpw> Codec<T> a(int $$0, int $$1, Codec<T> $$22) {
        return $$22.validate($$2 -> bpw.a($$0, $$1, $$2));
    }

    private static <T extends bpw> DataResult<T> a(int $$0, int $$1, T $$2) {
        if ($$2.a() < $$0) {
            return DataResult.error(() -> "Value provider too low: " + $$0 + " [" + $$2.a() + "-" + $$2.b() + "]");
        }
        if ($$2.b() > $$1) {
            return DataResult.error(() -> "Value provider too high: " + $$1 + " [" + $$2.a() + "-" + $$2.b() + "]");
        }
        return DataResult.success($$2);
    }

    public abstract int a(ayw var1);

    public abstract int a();

    public abstract int b();

    public abstract bpx<?> c();
}

