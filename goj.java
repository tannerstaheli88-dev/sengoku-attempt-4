/*
 * Decompiled with CFR 0.152.
 */
public class goj
extends gov<chk, fvv<chk>> {
    private final fvv<chk> a;

    public goj(gmf<chk, fvv<chk>> $$0, fyg $$1) {
        super($$0);
        this.a = new fvv($$1.a(fyj.ar));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void a(fbi $$0, gez $$1, int $$2, chk $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        void $$12;
        int $$14;
        cse $$11;
        cuq $$10 = $$3.fO();
        cul cul2 = $$10.g();
        if (!(cul2 instanceof cse) || ($$11 = (cse)cul2).d() != cse.a.a) {
            return;
        }
        ((fvv)this.c()).a(this.a);
        this.a.a($$3, $$4, $$5, $$6);
        this.a.a($$3, $$4, $$5, $$7, $$8, $$9);
        if ($$10.a(awn.bx)) {
            int $$13 = axy.b.e(cxk.a($$10, -6265536));
        } else {
            $$14 = -1;
        }
        fbm $$15 = $$1.getBuffer(gfh.e($$12.b()));
        this.a.a($$0, $$15, $$2, gqc.d, $$14);
    }
}

