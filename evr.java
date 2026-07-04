/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

public class evr {
    private static final Codec<evq> d = lt.H.r().dispatch(evq::a, evp::a);
    public static final Codec<evq> a = Codec.lazyInitialized(() -> Codec.either(evo.c, d).xmap(Either::unwrap, $$0 -> {
        Either either;
        if ($$0 instanceof evo) {
            evo $$1 = (evo)$$0;
            either = Either.left((Object)$$1);
        } else {
            either = Either.right((Object)$$0);
        }
        return either;
    }));
    public static final evp b = evr.a("storage", evs.a);
    public static final evp c = evr.a("context", evo.b);

    private static evp a(String $$0, MapCodec<? extends evq> $$1) {
        return jz.a(lt.H, akr.b($$0), new evp($$1));
    }
}

