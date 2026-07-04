/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface dye<T extends dyd> {
    public static final dye<dxv> a = dye.a("block", new dxv.a());
    public static final dye<dxx> b = dye.a("entity", new dxx.a());

    public MapCodec<T> a();

    public yx<? super wk, T> b();

    public static <S extends dye<T>, T extends dyd> S a(String $$0, S $$1) {
        return (S)jz.a(lt.t, $$0, $$1);
    }
}

