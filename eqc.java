/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class eqc
extends Record {
    private final aqu d;
    private final exc e;
    private final exc f;
    private final float g;
    private final float h;
    private final boolean i;
    private final a j;
    public static final a a = $$0 -> {};
    public static final a b = eqc::a;
    public static final a c = eqc::b;

    public eqc(aqu $$0, exc $$1, exc $$2, float $$3, float $$4, a $$5) {
        this($$0, $$1, $$2, $$3, $$4, false, $$5);
    }

    public eqc(aqu $$0, bsr $$1, a $$2) {
        this($$0, eqc.a($$0, $$1), exc.b, 0.0f, 0.0f, false, $$2);
    }

    public eqc(aqu $$0, exc $$1, exc $$2, float $$3, float $$4, boolean $$5, a $$6) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
        this.i = $$5;
        this.j = $$6;
    }

    private static void a(bsr $$0) {
        if ($$0 instanceof aqv) {
            aqv $$1 = (aqv)$$0;
            $$1.c.b(new adh(1032, jd.c, 0, false));
        }
    }

    private static void b(bsr $$0) {
        $$0.f(jd.a($$0.dm()));
    }

    public static eqc a(aqu $$0, bsr $$1, a $$2) {
        return new eqc($$0, eqc.a($$0, $$1), exc.b, 0.0f, 0.0f, true, $$2);
    }

    private static exc a(aqu $$0, bsr $$1) {
        return $$1.a($$0, $$0.V()).c();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eqc.class, "newLevel;pos;speed;yRot;xRot;missingRespawnBlock;postDimensionTransition", "d", "e", "f", "g", "h", "i", "j"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eqc.class, "newLevel;pos;speed;yRot;xRot;missingRespawnBlock;postDimensionTransition", "d", "e", "f", "g", "h", "i", "j"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eqc.class, "newLevel;pos;speed;yRot;xRot;missingRespawnBlock;postDimensionTransition", "d", "e", "f", "g", "h", "i", "j"}, this, $$0);
    }

    public aqu a() {
        return this.d;
    }

    public exc b() {
        return this.e;
    }

    public exc c() {
        return this.f;
    }

    public float d() {
        return this.g;
    }

    public float e() {
        return this.h;
    }

    public boolean f() {
        return this.i;
    }

    public a g() {
        return this.j;
    }

    @FunctionalInterface
    public static interface a {
        public void onTransition(bsr var1);

        default public a then(a $$0) {
            return $$1 -> {
                this.onTransition($$1);
                $$0.onTransition($$1);
            };
        }
    }
}

