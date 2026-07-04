/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.Optional;

public interface dyd {
    public static final Codec<dyd> c = lt.t.r().dispatch(dyd::a, dye::a);
    public static final yx<wk, dyd> d = yv.a(lu.ab).b(dyd::a, dye::b);

    public Optional<exc> a(dcw var1);

    public dye<? extends dyd> a();
}

