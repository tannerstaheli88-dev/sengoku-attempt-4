/*
 * Decompiled with CFR 0.152.
 */
public abstract sealed class doa
extends Enum<doa> {
    public static final /* enum */ doa a = new doa(){

        @Override
        public boolean a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
            return dfy.a($$0.l($$1, $$2), $$3);
        }
    };
    public static final /* enum */ doa b = new doa(){
        private final int d = 1;
        private final exv e = dfy.a(7.0, 0.0, 7.0, 9.0, 10.0, 9.0);

        @Override
        public boolean a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
            return !exs.c($$0.l($$1, $$2).a($$3), this.e, exg.c);
        }
    };
    public static final /* enum */ doa c = new doa(){
        private final int d = 2;
        private final exv e = exs.a(exs.b(), dfy.a(2.0, 0.0, 2.0, 14.0, 16.0, 14.0), exg.e);

        @Override
        public boolean a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
            return !exs.c($$0.l($$1, $$2).a($$3), this.e, exg.c);
        }
    };
    private static final /* synthetic */ doa[] d;

    public static doa[] values() {
        return (doa[])d.clone();
    }

    public static doa valueOf(String $$0) {
        return Enum.valueOf(doa.class, $$0);
    }

    public abstract boolean a(dtc var1, dcc var2, jd var3, ji var4);

    private static /* synthetic */ doa[] a() {
        return new doa[]{a, b, c};
    }

    static {
        d = doa.a();
    }
}

