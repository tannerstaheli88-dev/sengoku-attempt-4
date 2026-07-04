/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntList
 */
import it.unimi.dsi.fastutil.ints.IntList;

public class fhu {
    private static final int a = -1;
    private final js<fht> b = new js(32);

    public static fhu a(fhq $$02) {
        fhu $$12 = new fhu();
        $$12.a((cuq $$0, int $$1) -> $$1 > 0 ? -1 : cxk.a($$0, -6265536), cut.py, cut.pz, cut.pA, cut.pB, cut.uJ);
        $$12.a((cuq $$0, int $$1) -> $$1 != 1 ? -1 : cxk.a($$0, 0), cut.or);
        $$12.a((cuq $$0, int $$1) -> dcu.a(0.5, 1.0), dga.iH, dga.iI);
        $$12.a((cuq $$0, int $$1) -> {
            if ($$1 != 1) {
                return -1;
            }
            cxl $$2 = $$0.a(kq.U);
            IntList $$3 = $$2 != null ? $$2.b() : IntList.of();
            int $$4 = $$3.size();
            if ($$4 == 0) {
                return -7697782;
            }
            if ($$4 == 1) {
                return axy.b.e($$3.getInt(0));
            }
            int $$5 = 0;
            int $$6 = 0;
            int $$7 = 0;
            for (int $$8 = 0; $$8 < $$4; ++$$8) {
                int $$9 = $$3.getInt($$8);
                $$5 += axy.b.b($$9);
                $$6 += axy.b.c($$9);
                $$7 += axy.b.d($$9);
            }
            return axy.b.a($$5 / $$4, $$6 / $$4, $$7 / $$4);
        }, cut.uv);
        $$12.a((cuq $$0, int $$1) -> {
            if ($$1 > 0) {
                return -1;
            }
            return axy.b.e($$0.a(kq.G, cwu.a).b());
        }, cut.sk, cut.vo, cut.vr, cut.vq);
        for (cwa $$22 : cwa.h()) {
            $$12.a((cuq $$1, int $$2) -> axy.b.e($$22.a($$2)), $$22);
        }
        $$12.a((cuq $$1, int $$2) -> {
            dtc $$3 = ((cso)$$1.g()).d().o();
            return $$02.a($$3, null, null, $$2);
        }, dga.i, dga.bt, dga.bu, dga.ff, dga.aE, dga.aF, dga.aG, dga.aH, dga.aI, dga.aK, dga.fm);
        $$12.a((cuq $$0, int $$1) -> dcq.d(), dga.aL);
        $$12.a((cuq $$0, int $$1) -> $$1 == 0 ? -1 : axy.b.e($$0.a(kq.A, cxs.c).a()), cut.rU);
        return $$12;
    }

    public int a(cuq $$0, int $$1) {
        fht $$2 = this.b.a(lt.g.a($$0.g()));
        return $$2 == null ? -1 : $$2.getColor($$0, $$1);
    }

    public void a(fht $$0, dcv ... $$1) {
        for (dcv $$2 : $$1) {
            this.b.a($$0, cul.a($$2.r()));
        }
    }
}

