/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.OptionalInt;

public class fjg
extends fij {
    private OptionalInt a = OptionalInt.empty();
    private OptionalInt b = OptionalInt.empty();
    private final aze<a, fjf> c = ad.a($$1 -> {
        if ($$1.c.isPresent()) {
            return fjf.a($$3, $$1.b, $$1.c.getAsInt(), $$1.a);
        }
        return fjf.a($$3, $$1.a, $$1.b);
    });
    private boolean d = false;

    public fjg(wz $$0, fhx $$1) {
        this(0, 0, $$0, $$1);
    }

    public fjg(int $$0, int $$12, wz $$2, fhx $$3) {
        super($$0, $$12, 0, 0, $$2, $$3);
        this.j = false;
    }

    public fjg c(int $$0) {
        super.a($$0);
        return this;
    }

    public fjg d(int $$0) {
        this.a = OptionalInt.of($$0);
        return this;
    }

    public fjg e(int $$0) {
        this.b = OptionalInt.of($$0);
        return this;
    }

    public fjg b(boolean $$0) {
        this.d = $$0;
        return this;
    }

    @Override
    public int y() {
        return this.c.a(this.c()).b();
    }

    @Override
    public int w() {
        return this.c.a(this.c()).a() * this.a().b;
    }

    @Override
    public void b(fhz $$0, int $$1, int $$2, float $$3) {
        fjf $$4 = this.c.a(this.c());
        int $$5 = this.D();
        int $$6 = this.E();
        int $$7 = this.a().b;
        int $$8 = this.b();
        if (this.d) {
            $$4.a($$0, $$5 + this.y() / 2, $$6, $$7, $$8);
        } else {
            $$4.b($$0, $$5, $$6, $$7, $$8);
        }
    }

    private a c() {
        return new a(this.z(), this.a.orElse(Integer.MAX_VALUE), this.b);
    }

    @Override
    public /* synthetic */ fij a(int n2) {
        return this.c(n2);
    }

    static final class a
    extends Record {
        final wz a;
        final int b;
        final OptionalInt c;

        a(wz $$0, int $$1, OptionalInt $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "message;maxWidth;maxRows", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "message;maxWidth;maxRows", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "message;maxWidth;maxRows", "a", "b", "c"}, this, $$0);
        }

        public wz a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        public OptionalInt c() {
            return this.c;
        }
    }
}

