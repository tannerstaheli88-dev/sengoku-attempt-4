/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dot
extends djm {
    public static final MapCodec<dot> c = dot.b(dot::new);
    public static final exv e = dfy.a(4.0, 0.0, 4.0, 12.0, 16.0, 12.0);

    public MapCodec<dot> a() {
        return c;
    }

    public dot(dtb.d $$0) {
        super($$0, ji.b, e, false);
    }

    @Override
    protected djn c() {
        return (djn)dga.oB;
    }
}

