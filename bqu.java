/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class bqu
extends Record {
    private final String d;
    public static final bqu a = new bqu("");
    public static final Codec<bqu> b = Codec.STRING.xmap(bqu::new, bqu::a);
    public static final String c = "Lock";

    public bqu(String $$0) {
        this.d = $$0;
    }

    public boolean a(cuq $$0) {
        if (this.d.isEmpty()) {
            return true;
        }
        wz $$1 = $$0.a(kq.g);
        return $$1 != null && this.d.equals($$1.getString());
    }

    public void a(ub $$0) {
        if (!this.d.isEmpty()) {
            $$0.a(c, this.d);
        }
    }

    public static bqu b(ub $$0) {
        if ($$0.b(c, 8)) {
            return new bqu($$0.l(c));
        }
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bqu.class, "key", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bqu.class, "key", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bqu.class, "key", "d"}, this, $$0);
    }

    public String a() {
        return this.d;
    }
}

