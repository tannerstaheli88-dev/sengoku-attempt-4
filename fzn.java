/*
 * Decompiled with CFR 0.152.
 */
public class fzn {
    private final geb a;
    private final fzf b;
    private final gex c;
    private a d = fzn$a.a;

    public fzn(geb $$0, fzf $$1, gex $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
    }

    public void a() {
        switch (this.d.ordinal()) {
            case 0: 
            case 2: {
                break;
            }
            case 1: {
                jd $$0 = this.a.do();
                boolean $$1 = this.b.d($$0.v());
                if (!$$1 && !this.c.b($$0) && !this.a.R_() && this.a.bE()) break;
                this.d = fzn$a.c;
            }
        }
    }

    public boolean b() {
        return this.d == fzn$a.c;
    }

    public void c() {
        if (this.d == fzn$a.a) {
            this.d = fzn$a.b;
        }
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
            d = fzn$a.a();
        }
    }
}

