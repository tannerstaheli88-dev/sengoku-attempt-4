/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class chk
extends chi
implements buo<chr> {
    private static final ajw<Integer> cc = aka.a(chk.class, ajy.b);
    private static final bsu cd = bsx.ab.n().a(bst.a().a(bss.a, 0.0f, bsx.ab.m() + 0.125f, 0.0f)).a(0.5f);

    public chk(bsx<? extends chk> $$0, dcw $$1) {
        super((bsx<? extends chi>)$$0, $$1);
    }

    @Override
    protected void a(ayw $$0) {
        this.f(buw.s).a(chk.a($$0::a));
        this.f(buw.v).a(chk.b($$0::j));
        this.f(buw.o).a(chk.a($$0::j));
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cc, 0);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("Variant", this.x());
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.x($$0.h("Variant"));
    }

    private void x(int $$0) {
        this.ao.a(cc, $$0);
    }

    private int x() {
        return this.ao.a(cc);
    }

    private void a(chr $$0, chm $$1) {
        this.x($$0.a() & 0xFF | $$1.a() << 8 & 0xFF00);
    }

    public chr s() {
        return chr.a(this.x() & 0xFF);
    }

    @Override
    public void a(chr $$0) {
        this.x($$0.a() & 0xFF | this.x() & 0xFFFFFF00);
    }

    public chm t() {
        return chm.a((this.x() & 0xFF00) >> 8);
    }

    @Override
    public void a(bqk $$0) {
        cuq $$1 = this.fO();
        super.a($$0);
        cuq $$2 = this.fO();
        if (this.ai > 20 && this.l($$2) && $$1 != $$2) {
            this.a(avp.mI, 0.5f, 1.0f);
        }
    }

    @Override
    protected void a(dnm $$0) {
        super.a($$0);
        if (this.ah.a(10) == 0) {
            this.a(avp.mJ, $$0.a() * 0.6f, $$0.b());
        }
    }

    @Override
    protected avo v() {
        return avp.mG;
    }

    @Override
    protected avo n_() {
        return avp.mK;
    }

    @Override
    @Nullable
    protected avo gm() {
        return avp.mL;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.mN;
    }

    @Override
    protected avo gJ() {
        return avp.mH;
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        boolean $$2;
        boolean bl2 = $$2 = !this.o_() && this.gz() && $$0.fN();
        if (this.bT() || $$2) {
            return super.b($$0, $$1);
        }
        cuq $$3 = $$0.b($$1);
        if (!$$3.e()) {
            if (this.o($$3)) {
                return this.c($$0, $$3);
            }
            if (!this.gz()) {
                this.gQ();
                return bqr.a(this.dO().B);
            }
        }
        return super.b($$0, $$1);
    }

    @Override
    public boolean a(cfe $$0) {
        if ($$0 == this) {
            return false;
        }
        if ($$0 instanceof chj || $$0 instanceof chk) {
            return this.gS() && ((chi)$$0).gS();
        }
        return false;
    }

    @Override
    @Nullable
    public bsl a(aqu $$0, bsl $$1) {
        if ($$1 instanceof chj) {
            chn $$2 = bsx.at.a($$0);
            if ($$2 != null) {
                this.a($$1, $$2);
            }
            return $$2;
        }
        chk $$3 = (chk)$$1;
        chk $$4 = bsx.ab.a($$0);
        if ($$4 != null) {
            chm $$12;
            chr $$8;
            int $$5 = this.ah.a(9);
            if ($$5 < 4) {
                chr $$6 = this.s();
            } else if ($$5 < 8) {
                chr $$7 = $$3.s();
            } else {
                $$8 = ad.a(chr.values(), this.ah);
            }
            int $$9 = this.ah.a(5);
            if ($$9 < 2) {
                chm $$10 = this.t();
            } else if ($$9 < 4) {
                chm $$11 = $$3.t();
            } else {
                $$12 = ad.a(chm.values(), this.ah);
            }
            $$4.a($$8, $$12);
            this.a($$1, $$4);
        }
        return $$4;
    }

    @Override
    public boolean d(bsy $$0) {
        return true;
    }

    @Override
    public boolean l(cuq $$0) {
        cse $$1;
        cul cul2 = $$0.g();
        return cul2 instanceof cse && ($$1 = (cse)cul2).d() == cse.a.a;
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        chr $$6;
        ayw $$4 = $$0.E_();
        if ($$3 instanceof a) {
            chr $$5 = ((a)$$3).a;
        } else {
            $$6 = ad.a(chr.values(), $$4);
            $$3 = new a($$6);
        }
        this.a($$6, ad.a(chm.values(), $$4));
        return super.a($$0, $$1, $$2, $$3);
    }

    @Override
    public bsu e(bua $$0) {
        return this.o_() ? cd : super.e($$0);
    }

    @Override
    public /* synthetic */ Object d() {
        return this.s();
    }

    public static class a
    extends bsl.a {
        public final chr a;

        public a(chr $$0) {
            super(true);
            this.a = $$0;
        }
    }
}

