/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.function.Function;
import javax.annotation.Nullable;

public interface bw {
    public static final Codec<bw> a = lt.ar.r().dispatch(bw::a, Function.identity());

    public MapCodec<? extends bw> a();

    public boolean a(bsr var1, aqu var2, @Nullable exc var3);
}

