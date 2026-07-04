/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dpm
extends dfy {
    public static final MapCodec<dpm> a = dpm.b(dpm::new);

    public MapCodec<dpm> a() {
        return a;
    }

    public dpm(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, bsr $$3) {
        btn $$5;
        exc $$4 = new exc(0.25, 0.05f, 0.25);
        if ($$3 instanceof btn && ($$5 = (btn)$$3).b(bsb.K)) {
            $$4 = new exc(0.5, 0.25, 0.5);
        }
        $$3.a($$0, $$4);
    }
}

