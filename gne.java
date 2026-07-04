/*
 * Decompiled with CFR 0.152.
 */
public class gne
extends glp<cmk, fxv<cmk>> {
    private static final akr a = akr.b("textures/entity/villager/villager.png");

    public gne(gkj.a $$0) {
        super($$0, new fxv($$0.a(fyj.bQ)), 0.5f);
        this.a(new goa<cmk, fxv<cmk>>(this, $$0.f(), $$0.d()));
        this.a(new gpg<cmk, fxv<cmk>>(this, $$0.e(), "villager"));
        this.a(new gnz<cmk, fxv<cmk>>(this, $$0.d()));
    }

    @Override
    public akr a(cmk $$0) {
        return a;
    }

    @Override
    protected void a(cmk $$0, fbi $$1, float $$2) {
        float $$3 = 0.9375f * $$0.ea();
        $$1.b($$3, $$3, $$3);
    }

    @Override
    protected float b(cmk $$0) {
        float $$1 = super.b($$0);
        if ($$0.o_()) {
            return $$1 * 0.5f;
        }
        return $$1;
    }

    @Override
    protected /* synthetic */ float f(btn btn2) {
        return this.b((cmk)btn2);
    }

    @Override
    protected /* synthetic */ float c(bsr bsr2) {
        return this.b((cmk)bsr2);
    }
}

