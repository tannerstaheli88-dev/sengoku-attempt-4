/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dhe
extends dlm {
    public static final MapCodec<dhe> a = dhe.b(dhe::new);

    public MapCodec<dhe> a() {
        return a;
    }

    protected dhe(dtb.d $$0) {
        super(0.3125f, $$0);
        this.k((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)this.E.b()).a(b, false)).a(c, false)).a(d, false)).a(e, false)).a(f, false)).a(g, false));
    }

    @Override
    public dtc a(cyd $$0) {
        return dhe.a((dcc)$$0.q(), $$0.a(), this.o());
    }

    public static dtc a(dcc $$0, jd $$1, dtc $$2) {
        dtc $$3 = $$0.a_($$1.e());
        dtc $$4 = $$0.a_($$1.d());
        dtc $$5 = $$0.a_($$1.f());
        dtc $$6 = $$0.a_($$1.i());
        dtc $$7 = $$0.a_($$1.g());
        dtc $$8 = $$0.a_($$1.h());
        dfy $$9 = $$2.b();
        return (dtc)((dtc)((dtc)((dtc)((dtc)((dtc)$$2.b(g, $$3.a($$9) || $$3.a(dga.kv) || $$3.a(dga.fz))).b(f, $$4.a($$9) || $$4.a(dga.kv))).b(b, $$5.a($$9) || $$5.a(dga.kv))).b(c, $$6.a($$9) || $$6.a(dga.kv))).b(d, $$7.a($$9) || $$7.a(dga.kv))).b(e, $$8.a($$9) || $$8.a(dga.kv));
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if (!$$0.a($$3, $$4)) {
            $$3.a($$4, this, 1);
            return super.a($$0, $$1, $$2, $$3, $$4, $$5);
        }
        boolean $$6 = $$2.a(this) || $$2.a(dga.kv) || $$1 == ji.a && $$2.a(dga.fz);
        return (dtc)$$0.a((duf)h.get($$1), $$6);
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (!$$0.a((dcz)$$1, $$2)) {
            $$1.b($$2, true);
        }
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        dtc $$3 = $$1.a_($$2.e());
        boolean $$4 = !$$1.a_($$2.d()).i() && !$$3.i();
        for (ji $$5 : ji.c.a) {
            jd $$6 = $$2.a($$5);
            dtc $$7 = $$1.a_($$6);
            if (!$$7.a(this)) continue;
            if ($$4) {
                return false;
            }
            dtc $$8 = $$1.a_($$6.e());
            if (!$$8.a(this) && !$$8.a(dga.fz)) continue;
            return true;
        }
        return $$3.a(this) || $$3.a(dga.fz);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, c, d, e, f, g);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }
}

