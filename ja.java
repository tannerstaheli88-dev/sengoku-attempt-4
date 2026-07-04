/*
 * Decompiled with CFR 0.152.
 */
public abstract sealed class ja
extends Enum<ja> {
    public static final /* enum */ ja a = new ja(){

        @Override
        public int a(int $$0, int $$1, int $$2, ji.a $$3) {
            return $$3.a($$0, $$1, $$2);
        }

        @Override
        public double a(double $$0, double $$1, double $$2, ji.a $$3) {
            return $$3.a($$0, $$1, $$2);
        }

        @Override
        public ji.a a(ji.a $$0) {
            return $$0;
        }

        @Override
        public ja a() {
            return this;
        }
    };
    public static final /* enum */ ja b = new ja(){

        @Override
        public int a(int $$0, int $$1, int $$2, ji.a $$3) {
            return $$3.a($$2, $$0, $$1);
        }

        @Override
        public double a(double $$0, double $$1, double $$2, ji.a $$3) {
            return $$3.a($$2, $$0, $$1);
        }

        @Override
        public ji.a a(ji.a $$0) {
            return d[Math.floorMod($$0.ordinal() + 1, 3)];
        }

        @Override
        public ja a() {
            return c;
        }
    };
    public static final /* enum */ ja c = new ja(){

        @Override
        public int a(int $$0, int $$1, int $$2, ji.a $$3) {
            return $$3.a($$1, $$2, $$0);
        }

        @Override
        public double a(double $$0, double $$1, double $$2, ji.a $$3) {
            return $$3.a($$1, $$2, $$0);
        }

        @Override
        public ji.a a(ji.a $$0) {
            return d[Math.floorMod($$0.ordinal() - 1, 3)];
        }

        @Override
        public ja a() {
            return b;
        }
    };
    public static final ji.a[] d;
    public static final ja[] e;
    private static final /* synthetic */ ja[] f;

    public static ja[] values() {
        return (ja[])f.clone();
    }

    public static ja valueOf(String $$0) {
        return Enum.valueOf(ja.class, $$0);
    }

    public abstract int a(int var1, int var2, int var3, ji.a var4);

    public abstract double a(double var1, double var3, double var5, ji.a var7);

    public abstract ji.a a(ji.a var1);

    public abstract ja a();

    public static ja a(ji.a $$0, ji.a $$1) {
        return e[Math.floorMod($$1.ordinal() - $$0.ordinal(), 3)];
    }

    private static /* synthetic */ ja[] b() {
        return new ja[]{a, b, c};
    }

    static {
        f = ja.b();
        d = ji.a.values();
        e = ja.values();
    }
}

