/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class chs
extends chi {
    private static final bsu cc = bsx.bv.n().a(bst.a().a(bss.a, 0.0f, bsx.bv.m() - 0.03125f, 0.0f)).a(0.5f);

    public chs(bsx<? extends chs> $$0, dcw $$1) {
        super((bsx<? extends chi>)$$0, $$1);
    }

    public static buv.a s() {
        return chs.gK().a(buw.s, 15.0).a(buw.v, 0.2f);
    }

    public static boolean c(bsx<? extends cfe> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        if (btr.a($$2)) {
            return btr.b($$2) || chs.a($$1, $$3);
        }
        return cfe.b($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    protected void a(ayw $$0) {
        this.f(buw.o).a(chs.a($$0::j));
    }

    @Override
    protected avo v() {
        return avp.DA;
    }

    @Override
    protected avo n_() {
        return avp.DB;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.DC;
    }

    @Override
    @Nullable
    public bsl a(aqu $$0, bsl $$1) {
        return bsx.bv.a($$0);
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        if (!this.gz()) {
            return bqr.e;
        }
        return super.b($$0, $$1);
    }

    @Override
    protected void gA() {
    }

    @Override
    public bsu e(bua $$0) {
        return this.o_() ? cc : super.e($$0);
    }
}

