/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dgl
extends dms {
    public static final MapCodec<dgl> a = dgl.b(dgl::new);
    public static final dtw b = dts.R;

    public MapCodec<dgl> a() {
        return a;
    }

    public dgl(dtb.d $$0) {
        super($$0);
        this.k((dtc)this.o().a(b, ji.c));
    }

    @Override
    @Nullable
    public dqh a(jd $$0, dtc $$1) {
        return new dqm($$0, $$1);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$02, dtc $$12, dqj<T> $$22) {
        if (!$$02.B) {
            return dgl.a($$22, dqj.J, (dcw $$0, jd $$1, dtc $$2, ? super E $$3) -> dyi.c.a($$0, $$3.gm(), $$3.gn()));
        }
        return null;
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        return (dtc)super.a($$0).a(b, $$0.g());
    }

    @Override
    public int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        if ($$3 != $$0.c(b)) {
            return super.a($$0, $$1, $$2, $$3);
        }
        return 0;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        super.a($$0);
        $$0.a(new duf[]{b});
    }

    @Override
    public dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(b, $$1.a($$0.c(b)));
    }

    @Override
    public dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(b)));
    }

    @Override
    public int c() {
        return 10;
    }
}

