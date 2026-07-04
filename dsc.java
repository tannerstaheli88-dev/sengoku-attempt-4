/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DynamicOps
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DynamicOps;
import org.slf4j.Logger;

public class dsc
extends dqh
implements ddp,
dsf.b {
    private static final Logger a = LogUtils.getLogger();
    private dsf b;

    public dsc(jd $$0, dtc $$1) {
        super(dqj.Q, $$0, $$1);
        dse $$2 = dse.a;
        dse.a $$3 = dse.a.a;
        this.b = new dsf(this, $$2, $$3);
    }

    @Override
    protected void a(ub $$02, jo.a $$1) {
        super.a($$02, $$1);
        if ($$02.e("normal_config")) {
            ub $$2 = $$02.p("normal_config").i();
            $$02.a("ominous_config", $$2.a($$02.p("ominous_config")));
        }
        this.b.a().parse((DynamicOps)up.a, (Object)$$02).resultOrPartial(arg_0 -> ((Logger)a).error(arg_0)).ifPresent($$0 -> {
            this.b = $$0;
        });
        if (this.n != null) {
            this.f();
        }
    }

    @Override
    protected void b(ub $$02, jo.a $$12) {
        super.b($$02, $$12);
        this.b.a().encodeStart((DynamicOps)up.a, (Object)this.b).ifSuccess($$1 -> $$02.a((ub)$$1)).ifError($$0 -> a.warn("Failed to encode TrialSpawner {}", (Object)$$0.message()));
    }

    public acb b() {
        return acb.a(this);
    }

    @Override
    public ub a(jo.a $$0) {
        return this.b.f().a(this.n().c(doo.b));
    }

    @Override
    public boolean q() {
        return true;
    }

    @Override
    public void a(bsx<?> $$0, ayw $$1) {
        this.b.f().a(this.b, $$1, $$0);
        this.e();
    }

    public dsf c() {
        return this.b;
    }

    @Override
    public dsi d() {
        if (!this.n().b(dts.by)) {
            return dsi.a;
        }
        return this.n().c(dts.by);
    }

    @Override
    public void a(dcw $$0, dsi $$1) {
        this.e();
        $$0.b(this.o, (dtc)this.n().a(dts.by, $$1));
    }

    @Override
    public void f() {
        this.e();
        if (this.n != null) {
            this.n.a(this.o, this.n(), this.n(), 3);
        }
    }

    public /* synthetic */ zg az_() {
        return this.b();
    }
}

