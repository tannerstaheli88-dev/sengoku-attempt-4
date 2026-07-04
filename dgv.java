/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dgv
extends djn
implements dgb,
dgu {
    public static final MapCodec<dgv> c = dgv.b(dgv::new);
    private static final float g = 0.11f;

    public MapCodec<dgv> a() {
        return c;
    }

    public dgv(dtb.d $$0) {
        super($$0, ji.a, t_, false, 0.1);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(e, 0)).a(u_, false));
    }

    @Override
    protected int a(ayw $$0) {
        return 1;
    }

    @Override
    protected boolean g(dtc $$0) {
        return $$0.i();
    }

    @Override
    protected dfy b() {
        return dga.sw;
    }

    @Override
    protected dtc a(dtc $$0, dtc $$1) {
        return (dtc)$$1.a(u_, $$0.c(u_));
    }

    @Override
    protected dtc a(dtc $$0, ayw $$1) {
        return (dtc)super.a($$0, $$1).a(u_, $$1.i() < 0.11f);
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$2) {
        return new cuq(cut.wv);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        return dgu.a($$3, $$0, $$1, $$2);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        super.a($$0);
        $$0.a(new duf[]{u_});
    }

    @Override
    public boolean b(dcz $$0, jd $$1, dtc $$2) {
        return $$2.c(u_) == false;
    }

    @Override
    public boolean a(dcw $$0, ayw $$1, jd $$2, dtc $$3) {
        return true;
    }

    @Override
    public void a(aqu $$0, ayw $$1, jd $$2, dtc $$3) {
        $$0.a($$2, (dtc)$$3.a(u_, true), 2);
    }
}

