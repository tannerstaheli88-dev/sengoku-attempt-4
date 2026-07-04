/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Supplier;
import javax.annotation.Nullable;

public class fim
extends fid {
    public static final int f = 120;
    public static final int m = 150;
    public static final int n = 200;
    public static final int o = 20;
    public static final int p = 8;
    protected static final b q = $$0 -> (xn)$$0.get();
    protected final c r;
    protected final b s;

    public static a a(wz $$0, c $$1) {
        return new a($$0, $$1);
    }

    protected fim(int $$0, int $$1, int $$2, int $$3, wz $$4, c $$5, b $$6) {
        super($$0, $$1, $$2, $$3, $$4);
        this.r = $$5;
        this.s = $$6;
    }

    @Override
    public void b() {
        this.r.onPress(this);
    }

    @Override
    protected xn aQ_() {
        return this.s.createNarrationMessage(() -> super.aQ_());
    }

    @Override
    public void a(fmi $$0) {
        this.c($$0);
    }

    public static class a {
        private final wz a;
        private final c b;
        @Nullable
        private fjx c;
        private int d;
        private int e;
        private int f = 150;
        private int g = 20;
        private b h = q;

        public a(wz $$0, c $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        public a a(int $$0, int $$1) {
            this.d = $$0;
            this.e = $$1;
            return this;
        }

        public a a(int $$0) {
            this.f = $$0;
            return this;
        }

        public a b(int $$0, int $$1) {
            this.f = $$0;
            this.g = $$1;
            return this;
        }

        public a a(int $$0, int $$1, int $$2, int $$3) {
            return this.a($$0, $$1).b($$2, $$3);
        }

        public a a(@Nullable fjx $$0) {
            this.c = $$0;
            return this;
        }

        public a a(b $$0) {
            this.h = $$0;
            return this;
        }

        public fim a() {
            fim $$0 = new fim(this.d, this.e, this.f, this.g, this.a, this.b, this.h);
            $$0.a(this.c);
            return $$0;
        }
    }

    public static interface c {
        public void onPress(fim var1);
    }

    public static interface b {
        public xn createNarrationMessage(Supplier<xn> var1);
    }
}

