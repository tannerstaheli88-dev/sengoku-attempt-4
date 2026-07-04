/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class djo
extends dfy {
    public static final MapCodec<djo> d = djo.b(djo::new);

    protected MapCodec<? extends djo> a() {
        return d;
    }

    protected djo(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected boolean a(dtc $$0, dtc $$1, ji $$2) {
        if ($$1.a(this)) {
            return true;
        }
        return super.a($$0, $$1, $$2);
    }
}

