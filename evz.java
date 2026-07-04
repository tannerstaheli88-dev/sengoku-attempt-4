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

public class evz {
    private static final Codec<evy> h = lt.G.r().dispatch(evy::b, evx::a);
    public static final Codec<evy> a = Codec.lazyInitialized(() -> {
        Codec $$02 = Codec.withAlternative(h, (Codec)ewc.a.codec());
        return Codec.either(evv.b, (Codec)$$02).xmap(Either::unwrap, $$0 -> {
            Either either;
            if ($$0 instanceof evv) {
                evv $$1 = (evv)$$0;
                either = Either.left((Object)$$1);
            } else {
                either = Either.right((Object)$$0);
            }
            return either;
        });
    });
    public static final evx b = evz.a("constant", evv.a);
    public static final evx c = evz.a("uniform", ewc.a);
    public static final evx d = evz.a("binomial", evu.a);
    public static final evx e = evz.a("score", ewa.a);
    public static final evx f = evz.a("storage", ewb.a);
    public static final evx g = evz.a("enchantment_level", evw.a);

    private static evx a(String $$0, MapCodec<? extends evy> $$1) {
        return jz.a(lt.G, akr.b($$0), new evx($$1));
    }
}

