/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public class gfa
implements gez {
    private final gez.a a;
    private final gez.a b = gez.a(new fbf(1536));
    private int c = 255;
    private int d = 255;
    private int e = 255;
    private int f = 255;

    public gfa(gez.a $$0) {
        this.a = $$0;
    }

    @Override
    public fbm getBuffer(gfh $$0) {
        if ($$0.N()) {
            fbm $$1 = this.b.getBuffer($$0);
            return new a($$1, this.c, this.d, this.e, this.f);
        }
        fbm $$2 = this.a.getBuffer($$0);
        Optional<gfh> $$3 = $$0.M();
        if ($$3.isPresent()) {
            fbm $$4 = this.b.getBuffer($$3.get());
            a $$5 = new a($$4, this.c, this.d, this.e, this.f);
            return fbp.a((fbm)$$5, $$2);
        }
        return $$2;
    }

    public void a(int $$0, int $$1, int $$2, int $$3) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
    }

    public void a() {
        this.b.b();
    }

    record a(fbm a, int b) implements fbm
    {
        public a(fbm $$0, int $$1, int $$2, int $$3, int $$4) {
            this($$0, axy.b.a($$4, $$1, $$2, $$3));
        }

        @Override
        public fbm a(float $$0, float $$1, float $$2) {
            this.a.a($$0, $$1, $$2).a(this.b);
            return this;
        }

        @Override
        public fbm a(int $$0, int $$1, int $$2, int $$3) {
            return this;
        }

        @Override
        public fbm a(float $$0, float $$1) {
            this.a.a($$0, $$1);
            return this;
        }

        @Override
        public fbm a(int $$0, int $$1) {
            return this;
        }

        @Override
        public fbm b(int $$0, int $$1) {
            return this;
        }

        @Override
        public fbm b(float $$0, float $$1, float $$2) {
            return this;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "delegate;color", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "delegate;color", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "delegate;color", "a", "b"}, this, $$0);
        }
    }
}

