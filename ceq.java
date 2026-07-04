/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class ceq
implements dcj {
    private static final Logger a = LogUtils.getLogger();
    private boolean b;
    private a c = ceq$a.c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    @Override
    public int a(aqu $$0, boolean $$1, boolean $$2) {
        if ($$0.R() || !$$1) {
            this.c = ceq$a.c;
            this.b = false;
            return 0;
        }
        float $$3 = $$0.f(0.0f);
        if ((double)$$3 == 0.5) {
            a a2 = this.c = $$0.z.a(10) == 0 ? ceq$a.b : ceq$a.c;
        }
        if (this.c == ceq$a.c) {
            return 0;
        }
        if (!this.b) {
            if (this.a($$0)) {
                this.b = true;
            } else {
                return 0;
            }
        }
        if (this.e > 0) {
            --this.e;
            return 0;
        }
        this.e = 2;
        if (this.d > 0) {
            this.b($$0);
            --this.d;
        } else {
            this.c = ceq$a.c;
        }
        return 1;
    }

    private boolean a(aqu $$0) {
        for (cmx cmx2 : $$0.x()) {
            jd $$2;
            if (cmx2.R_() || !$$0.c($$2 = cmx2.do()) || $$0.t($$2).a(awd.af)) continue;
            for (int $$3 = 0; $$3 < 10; ++$$3) {
                float $$4 = $$0.z.i() * ((float)Math.PI * 2);
                this.f = $$2.u() + ayo.d(ayo.b($$4) * 32.0f);
                this.g = $$2.v();
                this.h = $$2.w() + ayo.d(ayo.a($$4) * 32.0f);
                if (this.a($$0, new jd(this.f, this.g, this.h)) == null) continue;
                this.e = 0;
                this.d = 20;
                break;
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private void b(aqu $$0) {
        void $$4;
        exc $$1 = this.a($$0, new jd(this.f, this.g, this.h));
        if ($$1 == null) {
            return;
        }
        try {
            ckw $$2 = new ckw($$0);
            $$2.a((ddl)$$0, $$0.d_($$2.do()), btr.h, null);
        }
        catch (Exception $$3) {
            a.warn("Failed to create zombie for village siege at {}", (Object)$$1, (Object)$$3);
            return;
        }
        $$4.b($$1.c, $$1.d, $$1.e, $$0.z.i() * 360.0f, 0.0f);
        $$0.a_((bsr)$$4);
    }

    @Nullable
    private exc a(aqu $$0, jd $$1) {
        for (int $$2 = 0; $$2 < 10; ++$$2) {
            int $$4;
            int $$5;
            int $$3 = $$1.u() + $$0.z.a(16) - 8;
            jd $$6 = new jd($$3, $$5 = $$0.a(dyy.a.b, $$3, $$4 = $$1.w() + $$0.z.a(16) - 8), $$4);
            if (!$$0.c($$6) || !ckd.b(bsx.bu, $$0, btr.h, $$6, $$0.z)) continue;
            return exc.c($$6);
        }
        return null;
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            d = ceq$a.a();
        }
    }
}

