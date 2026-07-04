/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public class feb
extends gwq {
    private final fod a;
    private final a b;
    private fjf c = fjf.a;

    public feb(fdj $$0, fod $$1) {
        super(fgg.a);
        this.a = $$1;
        this.b = feb.a($$0);
    }

    public feb(wz $$0, fod $$1) {
        super(fgg.a);
        this.a = $$1;
        this.b = feb.a($$0);
    }

    public feb(wz $$0, wz $$1, fod $$2) {
        super(fgg.a);
        this.a = $$2;
        this.b = feb.a($$0, $$1);
    }

    private static a a(fdj $$0) {
        fca $$1 = $$0.a;
        return feb.a(wz.a("mco.errorMessage.realmsService.realmsError", $$1.a()), $$1.b());
    }

    private static a a(wz $$0) {
        return feb.a(wz.c("mco.errorMessage.generic"), $$0);
    }

    private static a a(wz $$0, wz $$1) {
        return new a($$0, $$1);
    }

    @Override
    public void aT_() {
        this.c(fim.a(wy.h, (fim $$0) -> this.d()).a(this.m / 2 - 100, this.n - 52, 200, 20).a());
        this.c = fjf.a(this.o, this.b.b, this.m * 3 / 4);
    }

    @Override
    public void d() {
        this.l.a(this.a);
    }

    @Override
    public wz i() {
        return wz.i().b(this.b.a).f(": ").b(this.b.b);
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        $$0.a(this.o, this.b.a, this.m / 2, 80, -1);
        this.c.a($$0, this.m / 2, 100, this.l.h.b, -2142128);
    }

    static final class a
    extends Record {
        final wz a;
        final wz b;

        a(wz $$0, wz $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "title;detail", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "title;detail", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "title;detail", "a", "b"}, this, $$0);
        }

        public wz a() {
            return this.a;
        }

        public wz b() {
            return this.b;
        }
    }
}

