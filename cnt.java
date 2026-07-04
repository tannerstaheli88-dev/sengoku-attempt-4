/*
 * Decompiled with CFR 0.152.
 */
public class cnt
extends cnj {
    public cnt(bsx<? extends cnt> $$0, dcw $$1) {
        super((bsx<? extends cnj>)$$0, $$1);
    }

    public cnt(dcw $$0, btn $$1, exc $$2) {
        super((bsx<? extends cnj>)bsx.aQ, $$1, $$2, $$0);
    }

    public cnt(dcw $$0, double $$1, double $$2, double $$3, exc $$4) {
        super((bsx<? extends cnj>)bsx.aQ, $$1, $$2, $$3, $$4, $$0);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void a(ewz $$0) {
        super.a($$0);
        dcw dcw2 = this.dO();
        if (!(dcw2 instanceof aqu)) {
            return;
        }
        aqu $$1 = (aqu)dcw2;
        bsr $$3 = $$0.a();
        bsr $$4 = this.s();
        int $$5 = $$3.aC();
        $$3.d(5.0f);
        brk $$6 = this.dP().a(this, $$4);
        if (!$$3.a($$6, 5.0f)) {
            $$3.h($$5);
        } else {
            void $$2;
            dae.a((aqu)$$2, $$3, $$6);
        }
    }

    @Override
    protected void a(ewy $$0) {
        super.a($$0);
        if (this.dO().B) {
            return;
        }
        bsr $$1 = this.s();
        if (!($$1 instanceof btp) || this.dO().ab().b(dcs.c)) {
            jd $$2 = $$0.a().a($$0.b());
            if (this.dO().u($$2)) {
                this.dO().b($$2, dfl.a(this.dO(), $$2));
            }
        }
    }

    @Override
    protected void a(exa $$0) {
        super.a($$0);
        if (!this.dO().B) {
            this.aq();
        }
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        return false;
    }
}

