/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class bvp<E extends btp, T extends btn>
extends bvh<E> {
    private static final int c = 1200;
    private int d;
    private a e = bvp$a.a;

    public bvp() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.n, (Object)((Object)cct.c), ccs.o, (Object)((Object)cct.a)), 1200);
    }

    @Override
    protected boolean a(aqu $$0, E $$1) {
        btn $$2 = bvp.b($$1);
        return ((btn)$$1).b(cut.vW) && bvj.b($$1, $$2) && bvj.a($$1, $$2, 0);
    }

    @Override
    protected boolean a(aqu $$0, E $$1, long $$2) {
        return ((btn)$$1).dT().a(ccs.o) && this.a($$0, $$1);
    }

    @Override
    protected void b(aqu $$0, E $$1, long $$2) {
        btn $$3 = bvp.b($$1);
        this.b((btp)$$1, $$3);
        this.a($$1, $$3);
    }

    @Override
    protected void c(aqu $$0, E $$1, long $$2) {
        if (((btn)$$1).fr()) {
            ((btn)$$1).fx();
        }
        if (((btn)$$1).b(cut.vW)) {
            ((cjq)$$1).b(false);
            ((btn)$$1).ft().b(kq.E, cxg.a);
        }
    }

    private void a(E $$0, btn $$1) {
        if (this.e == bvp$a.a) {
            ((btn)$$0).c(cnr.a($$0, cut.vW));
            this.e = bvp$a.b;
            ((cjq)$$0).b(true);
        } else if (this.e == bvp$a.b) {
            cuq $$3;
            int $$2;
            if (!((btn)$$0).fr()) {
                this.e = bvp$a.a;
            }
            if (($$2 = ((btn)$$0).fv()) >= ctc.b($$3 = ((btn)$$0).ft(), $$0)) {
                ((btn)$$0).fw();
                this.e = bvp$a.c;
                this.d = 20 + ((bsr)$$0).dR().a(20);
                ((cjq)$$0).b(false);
            }
        } else if (this.e == bvp$a.c) {
            --this.d;
            if (this.d == 0) {
                this.e = bvp$a.d;
            }
        } else if (this.e == bvp$a.d) {
            ((ckh)$$0).a($$1, 1.0f);
            this.e = bvp$a.a;
        }
    }

    private void b(btp $$0, btn $$1) {
        $$0.dT().a(ccs.n, new bvs($$1, true));
    }

    private static btn b(btn $$0) {
        return $$0.dT().c(ccs.o).get();
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (E)((btp)btn2), l2);
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (E)((btp)btn2), l2);
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            e = bvp$a.a();
        }
    }
}

