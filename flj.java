/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Function;
import java.util.function.Supplier;

public final class flj
extends Enum<flj>
implements ezl {
    public static final /* enum */ flj a = new flj(() -> flj.a(5, 8, ($$0, $$1) -> -1));
    public static final /* enum */ flj b = new flj(() -> {
        int $$02 = 5;
        int $$12 = 8;
        return flj.a(5, 8, ($$0, $$1) -> {
            boolean $$2 = $$0 == 0 || $$0 + 1 == 5 || $$1 == 0 || $$1 + 1 == 8;
            return $$2 ? -1 : 0;
        });
    });
    final faj c;
    private static final /* synthetic */ flj[] d;

    public static flj[] values() {
        return (flj[])d.clone();
    }

    public static flj valueOf(String $$0) {
        return Enum.valueOf(flj.class, $$0);
    }

    private static faj a(int $$0, int $$1, a $$2) {
        faj $$3 = new faj(faj.a.a, $$0, $$1, false);
        for (int $$4 = 0; $$4 < $$1; ++$$4) {
            for (int $$5 = 0; $$5 < $$0; ++$$5) {
                $$3.a($$5, $$4, $$2.getColor($$5, $$4));
            }
        }
        $$3.i();
        return $$3;
    }

    private flj(Supplier<faj> $$0) {
        this.c = $$0.get();
    }

    @Override
    public float getAdvance() {
        return this.c.a() + 1;
    }

    @Override
    public flh bake(Function<ezn, flh> $$0) {
        return $$0.apply(new ezn(){

            @Override
            public int a() {
                return flj.this.c.a();
            }

            @Override
            public int b() {
                return flj.this.c.b();
            }

            @Override
            public float d() {
                return 1.0f;
            }

            @Override
            public void a(int $$0, int $$1) {
                flj.this.c.a(0, $$0, $$1, false);
            }

            @Override
            public boolean c() {
                return true;
            }
        });
    }

    private static /* synthetic */ flj[] e() {
        return new flj[]{a, b};
    }

    static {
        d = flj.e();
    }

    @FunctionalInterface
    static interface a {
        public int getColor(int var1, int var2);
    }
}

