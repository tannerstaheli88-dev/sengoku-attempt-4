/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class chj
extends chh {
    public chj(bsx<? extends chj> $$0, dcw $$1) {
        super((bsx<? extends chh>)$$0, $$1);
    }

    @Override
    protected avo v() {
        return avp.hf;
    }

    @Override
    protected avo gJ() {
        return avp.hg;
    }

    @Override
    protected avo n_() {
        return avp.hi;
    }

    @Override
    @Nullable
    protected avo gm() {
        return avp.hj;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.hk;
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
    protected void gR() {
        this.a(avp.hl, 0.4f, 1.0f);
    }

    @Override
    @Nullable
    public bsl a(aqu $$0, bsl $$1) {
        bsx<chh> $$2 = $$1 instanceof chk ? bsx.at : bsx.z;
        chi $$3 = $$2.a($$0);
        if ($$3 != null) {
            this.a($$1, $$3);
        }
        return $$3;
    }
}

