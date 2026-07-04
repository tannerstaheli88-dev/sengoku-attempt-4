/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aei
extends Record
implements zg<abu> {
    private final agd e;
    private final byte f;
    public static final yx<wk, aei> a = zg.a(aei::a, aei::new);
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 3;

    private aei(wk $$0) {
        this(new agd($$0), $$0.readByte());
    }

    public aei(agd $$0, byte $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    private void a(wk $$0) {
        this.e.a($$0);
        $$0.k(this.f);
    }

    @Override
    public zi<aei> a() {
        return agg.al;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    public boolean a(byte $$0) {
        return (this.f & $$0) != 0;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aei.class, "commonPlayerSpawnInfo;dataToKeep", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aei.class, "commonPlayerSpawnInfo;dataToKeep", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aei.class, "commonPlayerSpawnInfo;dataToKeep", "e", "f"}, this, $$0);
    }

    public agd b() {
        return this.e;
    }

    public byte e() {
        return this.f;
    }
}

