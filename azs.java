/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class azs
extends Enum<azs> {
    public static final /* enum */ azs a = new azs();
    public static final Codec<azs> b;
    private static final /* synthetic */ azs[] c;

    public static azs[] values() {
        return (azs[])c.clone();
    }

    public static azs valueOf(String $$0) {
        return Enum.valueOf(azs.class, $$0);
    }

    private static /* synthetic */ azs[] a() {
        return new azs[]{a};
    }

    static {
        c = azs.a();
        b = Codec.unit((Object)((Object)a));
    }
}

