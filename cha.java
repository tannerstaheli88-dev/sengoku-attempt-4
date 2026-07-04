/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class cha
extends bvh<cgy> {
    public static final int c = 100;
    public static final int d = 6;
    public static final int e = 10;
    private static final float h = 1.75f;
    private static final float i = 0.75f;
    public static final int f = 100;
    public static final int g = 5;
    private int j;
    private int k;
    private final avo l;
    private final avo m;
    private exc n;
    private a o = cha$a.d;

    public cha(avo $$0, avo $$1) {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.b), ccs.n, (Object)((Object)cct.c), ccs.o, (Object)((Object)cct.a), ccs.Z, (Object)((Object)cct.b)), 100);
        this.l = $$0;
        this.m = $$1;
    }

    @Override
    protected boolean a(aqu $$0, cgy $$1) {
        btn $$2 = $$1.dT().c(ccs.o).get();
        boolean $$3 = this.a($$1, $$2);
        if (!$$3) {
            $$1.dT().b(ccs.o);
            this.b($$1, $$2);
        }
        return $$3 && $$1.at() != bua.i && cgy.j($$2);
    }

    @Override
    protected boolean a(aqu $$0, cgy $$1, long $$2) {
        return $$1.dT().a(ccs.o) && this.o != cha$a.d && !$$1.dT().a(ccs.Z);
    }

    @Override
    protected void b(aqu $$0, cgy $$1, long $$2) {
        btn $$3 = $$1.dT().c(ccs.o).get();
        bvj.a((btn)$$1, $$3);
        $$1.c((bsr)$$3);
        $$1.dT().a(ccs.m, new ccv($$3.dm(), 2.0f, 0));
        this.k = 10;
        this.o = cha$a.a;
    }

    @Override
    protected void c(aqu $$0, cgy $$1, long $$2) {
        $$1.dT().b(ccs.o);
        $$1.s();
        $$1.b(bua.a);
    }

    private void b(aqu $$0, cgy $$1) {
        bsr $$3;
        $$0.a(null, $$1, this.m, avq.g, 2.0f, 1.0f);
        Optional<bsr> $$2 = $$1.t();
        if ($$2.isPresent() && ($$3 = $$2.get()).bE()) {
            $$1.D($$3);
            if (!$$3.bE()) {
                $$3.a(bsr.c.a);
            }
        }
    }

    @Override
    protected void d(aqu $$0, cgy $$1, long $$2) {
        btn $$3 = $$1.dT().c(ccs.o).get();
        $$1.c((bsr)$$3);
        switch (this.o.ordinal()) {
            case 0: {
                if ($$3.f((bsr)$$1) < 1.75f) {
                    $$0.a(null, $$1, this.l, avq.g, 2.0f, 1.0f);
                    $$1.b(bua.j);
                    $$3.i($$3.dm().a($$1.dm()).d().a(0.75));
                    this.n = $$3.dm();
                    this.j = 0;
                    this.o = cha$a.b;
                    break;
                }
                if (this.k <= 0) {
                    $$1.dT().a(ccs.m, new ccv($$3.dm(), 2.0f, 0));
                    this.k = 10;
                    break;
                }
                --this.k;
                break;
            }
            case 1: {
                if (this.j++ < 6) break;
                this.o = cha$a.c;
                this.b($$0, $$1);
                break;
            }
            case 2: {
                if (this.j >= 10) {
                    this.o = cha$a.d;
                    break;
                }
                ++this.j;
                break;
            }
        }
    }

    private boolean a(cgy $$0, btn $$1) {
        eps $$2 = $$0.N().a((bsr)$$1, 0);
        return $$2 != null && $$2.m() < 1.75f;
    }

    private void b(cgy $$0, btn $$1) {
        boolean $$3;
        List $$2 = $$0.dT().c(ccs.aa).orElseGet(ArrayList::new);
        boolean bl2 = $$3 = !$$2.contains($$1.cz());
        if ($$2.size() == 5 && $$3) {
            $$2.remove(0);
        }
        if ($$3) {
            $$2.add($$1.cz());
        }
        $$0.dT().a(ccs.aa, $$2, 100L);
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.c(aqu2, (cgy)btn2, l2);
    }

    @Override
    protected /* synthetic */ void c(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (cgy)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (cgy)btn2, l2);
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
            e = cha$a.a();
        }
    }
}

