/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dml
extends dfy {
    public static final MapCodec<dml> h = dml.b(dml::new);
    public static final dua<ji.a> i = dts.I;

    public MapCodec<? extends dml> a() {
        return h;
    }

    public dml(dtb.d $$0) {
        super($$0);
        this.k((dtc)this.o().a(i, ji.a.b));
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return dml.b($$0, $$1);
    }

    public static dtc b(dtc $$0, dmm $$1) {
        switch ($$1) {
            case d: 
            case b: {
                switch ($$0.c(i)) {
                    case a: {
                        return (dtc)$$0.a(i, ji.a.c);
                    }
                    case c: {
                        return (dtc)$$0.a(i, ji.a.a);
                    }
                }
                return $$0;
            }
        }
        return $$0;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{i});
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(i, $$0.k().o());
    }
}

