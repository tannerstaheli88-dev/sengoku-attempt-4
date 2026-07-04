/*
 * Decompiled with CFR 0.152.
 */
public class gkp
extends gki<cnk> {
    private final glh a;

    public gkp(gkj.a $$0) {
        super($$0);
        this.a = $$0.b();
    }

    @Override
    public void a(cnk $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        $$3.a();
        $$3.a(this.d.b());
        if ($$0.t()) {
            $$3.a(a.f.rotationDegrees(180.0f));
            $$3.a(a.d.rotationDegrees(180.0f));
            $$3.a(a.b.rotationDegrees(90.0f));
        }
        this.a.a($$0.p(), cun.h, $$5, gqc.d, $$3, $$4, $$0.dO(), $$0.an());
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public akr a(cnk $$0) {
        return gqk.e;
    }
}

