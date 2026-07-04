/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dpo
extends djm {
    public static final MapCodec<dpo> c = dpo.b(dpo::new);
    public static final exv e = dfy.a(1.0, 0.0, 1.0, 15.0, 16.0, 15.0);

    public MapCodec<dpo> a() {
        return c;
    }

    public dpo(dtb.d $$0) {
        super($$0, ji.a, e, false);
    }

    @Override
    protected djn c() {
        return (djn)dga.oz;
    }
}

