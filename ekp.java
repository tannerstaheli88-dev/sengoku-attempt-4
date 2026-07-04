/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface ekp<SP extends eko> {
    public static final ekp<ekm> a = ekp.a("random_spread", ekm.a);
    public static final ekp<ekl> b = ekp.a("concentric_rings", ekl.a);

    public MapCodec<SP> codec();

    private static <SP extends eko> ekp<SP> a(String $$0, MapCodec<SP> $$1) {
        return jz.a(lt.P, $$0, () -> $$1);
    }
}

