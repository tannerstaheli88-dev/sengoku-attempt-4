/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface eoc<P extends eob> {
    public static final eoc<enz> a = eoc.a("clear", enz.a);
    public static final eoc<eoa> b = eoc.a("passthrough", eoa.b);
    public static final eoc<eny> c = eoc.a("append_static", eny.a);
    public static final eoc<enx> d = eoc.a("append_loot", enx.a);

    public MapCodec<P> codec();

    private static <P extends eob> eoc<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.n, $$0, () -> $$1);
    }
}

