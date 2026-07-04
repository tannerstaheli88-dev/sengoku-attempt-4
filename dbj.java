/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.function.Function;

public interface dbj {
    public static final Codec<dbj> a = lt.az.r().dispatch(dbj::a, Function.identity());

    public void a(cuq var1, dai.a var2, ayw var3, bqp var4);

    public MapCodec<? extends dbj> a();
}

