/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dmr
extends dfk {
    public static final MapCodec<dmr> a = dmr.b(dmr::new);
    public static final dtt b = dts.E;
    private final bpw c = bpt.a(5);

    public MapCodec<dmr> a() {
        return a;
    }

    public dmr(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(b, false));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if ($$0.c(b).booleanValue()) {
            $$1.a($$2, (dtc)$$0.a(b, false), 3);
        }
    }

    @Override
    @Nullable
    public dqh a(jd $$0, dtc $$1) {
        return new dro($$0, $$1);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        if ($$0.B) {
            return null;
        }
        return dmr.a($$2, dqj.K, dro::a);
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.c;
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, cuq $$3, boolean $$4) {
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$4) {
            this.a($$1, $$2, $$3, this.c);
        }
    }
}

