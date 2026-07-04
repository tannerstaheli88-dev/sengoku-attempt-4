/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class aax
extends Record
implements aaj {
    private final akq<dcw> c;
    private final ejj d;
    private final List<a> e;
    public static final yx<vw, aax> a = aaj.a(aax::a, aax::new);
    public static final aaj.b<aax> b = aaj.a("debug/structures");

    private aax(vw $$0) {
        this($$0.a(lu.ba), aax.b($$0), $$0.a(a::new));
    }

    public aax(akq<dcw> $$0, ejj $$1, List<a> $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    private void a(vw $$0) {
        $$0.b(this.c);
        aax.a($$0, this.d);
        $$0.a(this.e, ($$1, $$2) -> $$2.a($$0));
    }

    public aaj.b<aax> a() {
        return b;
    }

    static ejj b(vw $$0) {
        return new ejj($$0.readInt(), $$0.readInt(), $$0.readInt(), $$0.readInt(), $$0.readInt(), $$0.readInt());
    }

    static void a(vw $$0, ejj $$1) {
        $$0.p($$1.h());
        $$0.p($$1.i());
        $$0.p($$1.j());
        $$0.p($$1.k());
        $$0.p($$1.l());
        $$0.p($$1.m());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aax.class, "dimension;mainBB;pieces", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aax.class, "dimension;mainBB;pieces", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aax.class, "dimension;mainBB;pieces", "c", "d", "e"}, this, $$0);
    }

    public akq<dcw> b() {
        return this.c;
    }

    public ejj c() {
        return this.d;
    }

    public List<a> d() {
        return this.e;
    }

    public record a(ejj a, boolean b) {
        public a(vw $$0) {
            this(aax.b($$0), $$0.readBoolean());
        }

        public void a(vw $$0) {
            aax.a($$0, this.a);
            $$0.a(this.b);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "boundingBox;isStart", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "boundingBox;isStart", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "boundingBox;isStart", "a", "b"}, this, $$0);
        }
    }
}

