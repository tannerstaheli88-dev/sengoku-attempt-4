/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import javax.annotation.Nullable;

public interface eob {
    public static final Codec<eob> c = lt.n.r().dispatch(eob::a, eoc::codec);

    @Nullable
    public ub a(ayw var1, @Nullable ub var2);

    public eoc<?> a();
}

