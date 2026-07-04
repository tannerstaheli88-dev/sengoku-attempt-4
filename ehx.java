/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 */
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;

public abstract class ehx {
    private static final Codec<Either<dzs, ehx>> a = Codec.either(dzs.a, (Codec)lt.L.r().dispatch(ehx::a, ehy::codec));
    public static final Codec<ehx> c = a.xmap($$02 -> (ehx)$$02.map(ehw::a, $$0 -> $$0), $$0 -> $$0.a() == ehy.a ? Either.left((Object)((ehw)$$0).b()) : Either.right((Object)$$0));

    public abstract int a(ayw var1, dzv var2);

    public abstract ehy<?> a();
}

