/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class eyd
implements eyc {
    private static final String a = "Score";
    private static final String b = "Locked";
    private static final String c = "display";
    private static final String d = "format";
    private int e;
    private boolean f = true;
    @Nullable
    private wz g;
    @Nullable
    private yp h;

    @Override
    public int a() {
        return this.e;
    }

    public void a(int $$0) {
        this.e = $$0;
    }

    @Override
    public boolean b() {
        return this.f;
    }

    public void a(boolean $$0) {
        this.f = $$0;
    }

    @Nullable
    public wz d() {
        return this.g;
    }

    public void a(@Nullable wz $$0) {
        this.g = $$0;
    }

    @Override
    @Nullable
    public yp c() {
        return this.h;
    }

    public void b(@Nullable yp $$0) {
        this.h = $$0;
    }

    public ub a(jo.a $$0) {
        ub $$12 = new ub();
        $$12.a(a, this.e);
        $$12.a(b, this.f);
        if (this.g != null) {
            $$12.a(c, wz.a.a(this.g, $$0));
        }
        if (this.h != null) {
            yr.b.encodeStart($$0.a(up.a), (Object)this.h).ifSuccess($$1 -> $$12.a(d, (uy)$$1));
        }
        return $$12;
    }

    public static eyd a(ub $$0, jo.a $$12) {
        eyd $$2 = new eyd();
        $$2.e = $$0.h(a);
        $$2.f = $$0.q(b);
        if ($$0.b(c, 8)) {
            $$2.g = wz.a.a($$0.l(c), $$12);
        }
        if ($$0.b(d, 10)) {
            yr.b.parse($$12.a(up.a), (Object)$$0.c(d)).ifSuccess($$1 -> {
                $$0.h = $$1;
            });
        }
        return $$2;
    }
}

