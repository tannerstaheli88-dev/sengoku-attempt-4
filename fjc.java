/*
 * Decompiled with CFR 0.152.
 */
public class fjc
extends fim {
    private boolean a;

    public fjc(int $$0, int $$1, fim.c $$2) {
        super($$0, $$1, 20, 20, wz.c("narrator.button.difficulty_lock"), $$2, q);
    }

    @Override
    protected xn aQ_() {
        return wy.a(new wz[]{super.aQ_(), this.a() ? wz.c("narrator.button.difficulty_lock.locked") : wz.c("narrator.button.difficulty_lock.unlocked")});
    }

    public boolean a() {
        return this.a;
    }

    public void b(boolean $$0) {
        this.a = $$0;
    }

    @Override
    public void b(fhz $$0, int $$1, int $$2, float $$3) {
        a $$6;
        if (!this.j) {
            a $$4 = this.a ? fjc$a.c : fjc$a.f;
        } else if (this.B()) {
            a $$5 = this.a ? fjc$a.b : fjc$a.e;
        } else {
            $$6 = this.a ? fjc$a.a : fjc$a.d;
        }
        $$0.a($$6.g, this.D(), this.E(), this.g, this.h);
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(akr.b("widget/locked_button"));
        public static final /* enum */ a b = new a(akr.b("widget/locked_button_highlighted"));
        public static final /* enum */ a c = new a(akr.b("widget/locked_button_disabled"));
        public static final /* enum */ a d = new a(akr.b("widget/unlocked_button"));
        public static final /* enum */ a e = new a(akr.b("widget/unlocked_button_highlighted"));
        public static final /* enum */ a f = new a(akr.b("widget/unlocked_button_disabled"));
        final akr g;
        private static final /* synthetic */ a[] h;

        public static a[] values() {
            return (a[])h.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(akr $$0) {
            this.g = $$0;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d, e, f};
        }

        static {
            h = fjc$a.a();
        }
    }
}

