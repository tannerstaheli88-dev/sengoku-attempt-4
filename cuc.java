/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.DynamicOps
 */
import com.mojang.serialization.DynamicOps;
import java.util.List;
import java.util.Optional;

public class cuc
extends cul {
    private static final wz a = wz.c("painting.random").a(n.h);
    private final bsx<? extends ciz> b;

    public cuc(bsx<? extends ciz> $$0, cul.a $$1) {
        super($$1);
        this.b = $$0;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public bqr a(cyf $$0) {
        void $$11;
        jd $$1 = $$0.a();
        ji $$2 = $$0.k();
        jd $$3 = $$1.a($$2);
        cmx $$4 = $$0.o();
        cuq $$5 = $$0.n();
        if ($$4 != null && !this.a($$4, $$2, $$5, $$3)) {
            return bqr.f;
        }
        dcw $$6 = $$0.q();
        if (this.b == bsx.av) {
            Optional<cjc> $$7 = cjc.a($$6, $$3, $$2);
            if ($$7.isEmpty()) {
                return bqr.c;
            }
            ciz $$8 = $$7.get();
        } else if (this.b == bsx.ai) {
            cja $$9 = new cja($$6, $$3, $$2);
        } else if (this.b == bsx.V) {
            ciy $$10 = new ciy($$6, $$3, $$2);
        } else {
            return bqr.a($$6.B);
        }
        cxh $$12 = $$5.a(kq.M, cxh.a);
        if (!$$12.b()) {
            bsx.a($$6, $$4, (bsr)$$11, $$12);
        }
        if ($$11.s()) {
            if (!$$6.B) {
                $$11.C();
                $$6.a((bsr)$$4, dxz.t, $$11.dm());
                $$6.b((bsr)$$11);
            }
            $$5.h(1);
            return bqr.a($$6.B);
        }
        return bqr.c;
    }

    protected boolean a(cmx $$0, ji $$1, cuq $$2, jd $$3) {
        return !$$1.o().b() && $$0.a($$3, $$1, $$2);
    }

    @Override
    public void a(cuq $$0, cul.b $$1, List<wz> $$2, cwm $$3) {
        super.a($$0, $$1, $$2, $$3);
        jo.a $$4 = $$1.a();
        if ($$4 != null && this.b == bsx.av) {
            cxh $$5 = $$0.a(kq.M, cxh.a);
            if (!$$5.b()) {
                $$5.a((DynamicOps<uy>)$$4.a(up.a), cjc.e).result().ifPresentOrElse($$12 -> {
                    $$12.e().ifPresent($$1 -> {
                        $$2.add(wz.c($$1.a().c("painting", "title")).a(n.o));
                        $$2.add(wz.c($$1.a().c("painting", "author")).a(n.h));
                    });
                    $$2.add(wz.a("painting.dimensions", ((cjd)$$12.a()).b(), ((cjd)$$12.a()).c()));
                }, () -> $$2.add(a));
            } else if ($$3.b()) {
                $$2.add(a);
            }
        }
    }
}

