/*
 * Decompiled with CFR 0.152.
 */
public abstract class cjk
extends coj {
    protected cjk(bsx<? extends cjk> $$0, dcw $$1) {
        super((bsx<? extends coj>)$$0, $$1);
    }

    @Override
    protected void B() {
        super.B();
    }

    public a s() {
        return a.a;
    }

    @Override
    public boolean c(btn $$0) {
        if ($$0 instanceof cmf && $$0.o_()) {
            return false;
        }
        return super.c($$0);
    }

    @Override
    public boolean s(bsr $$0) {
        if (super.s($$0)) {
            return true;
        }
        if ($$0.am().a(awi.z)) {
            return this.ck() == null && $$0.ck() == null;
        }
        return false;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        public static final /* enum */ a e = new a();
        public static final /* enum */ a f = new a();
        public static final /* enum */ a g = new a();
        public static final /* enum */ a h = new a();
        private static final /* synthetic */ a[] i;

        public static a[] values() {
            return (a[])i.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d, e, f, g, h};
        }

        static {
            i = cjk$a.a();
        }
    }

    protected class b
    extends cbe {
        public b(coj $$1) {
            super($$1, false);
        }

        @Override
        public boolean b() {
            return super.b() && cjk.this.gB();
        }
    }
}

