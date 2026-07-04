/*
 * Decompiled with CFR 0.152.
 */
import java.util.UUID;

public class fso
extends fsk<gaj.a> {
    private static final wz C = wz.c("gui.abuseReport.name.title");
    private fje D;

    private fso(fod $$0, gao $$1, gaj.a $$2) {
        super(C, $$0, $$1, $$2);
    }

    public fso(fod $$0, gao $$1, UUID $$2, String $$3) {
        this($$0, $$1, new gaj.a($$2, $$3, $$1.a().b()));
    }

    public fso(fod $$0, gao $$1, gaj $$2) {
        this($$0, $$1, new gaj.a($$2, $$1.a().b()));
    }

    @Override
    protected void C() {
        xn $$02 = wz.b(((gaj)((gaj.a)this.A).e()).a()).a(n.o);
        this.z.a(new fjt(wz.a("gui.abuseReport.name.reporting", $$02), this.o), $$0 -> $$0.a().a(0, 8));
        this.D = this.a(280, this.o.b * 8, $$0 -> {
            ((gaj.a)this.A).a((String)$$0);
            this.E();
        });
        this.z.a(flv.a(this.o, this.D, r, $$0 -> $$0.e(12)));
    }

    @Override
    public boolean b(double $$0, double $$1, int $$2) {
        if (super.b($$0, $$1, $$2)) {
            return true;
        }
        return this.D.b($$0, $$1, $$2);
    }
}

