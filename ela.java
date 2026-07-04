/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface ela<P extends ekz> {
    public static final ela<eky> a = ela.a("single_pool_element", eky.b);
    public static final ela<ekx> b = ela.a("list_pool_element", ekx.a);
    public static final ela<ekt> c = ela.a("feature_pool_element", ekt.a);
    public static final ela<eks> d = ela.a("empty_pool_element", eks.a);
    public static final ela<ekw> e = ela.a("legacy_single_pool_element", ekw.a);

    public MapCodec<P> codec();

    public static <P extends ekz> ela<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.ag, $$0, () -> $$1);
    }
}

