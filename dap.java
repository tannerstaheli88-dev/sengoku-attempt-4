/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public record dap() {
    public static final dap a = new dap();
    public static final Codec<dap> b = Codec.unit(() -> a);
}

