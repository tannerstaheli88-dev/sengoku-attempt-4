/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dnf
extends dhs {
    public static final MapCodec<dnf> b = dnf.b(dnf::new);
    private static final wz c = wz.c("container.upgrade");

    public MapCodec<dnf> a() {
        return b;
    }

    protected dnf(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected bqv b(dtc $$0, dcw $$1, jd $$22) {
        return new brb(($$2, $$3, $$4) -> new crt($$2, $$3, cqg.a($$1, $$22)), c);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$1.B) {
            return bqr.a;
        }
        $$3.a($$0.b($$1, $$2));
        $$3.a(avz.aF);
        return bqr.c;
    }
}

