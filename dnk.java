/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dnk
extends dfl {
    public static final MapCodec<dnk> c = dnk.b(dnk::new);

    public MapCodec<dnk> a() {
        return c;
    }

    public dnk(dtb.d $$0) {
        super($$0, 2.0f);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if (this.a($$0, $$3, $$4)) {
            return this.o();
        }
        return dga.a.o();
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return dnk.m($$1.a_($$2.e()));
    }

    public static boolean m(dtc $$0) {
        return $$0.a(awe.aU);
    }

    @Override
    protected boolean f(dtc $$0) {
        return true;
    }
}

