/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
import com.mojang.authlib.GameProfile;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Duration;
import java.util.UUID;

public record xq(UUID a, cna b) {
    private final UUID a;
    private final cna b;

    public xv a(Duration $$0) {
        return new xv.a(this.b.a(), () -> this.b.b().a($$0));
    }

    public xt.b a(UUID $$0) {
        return new xt($$0, this.a).a(this.b);
    }

    public a a() {
        return new a(this.a, this.b.b());
    }

    public boolean b() {
        return this.b.b().a();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{xq.class, "sessionId;profilePublicKey", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{xq.class, "sessionId;profilePublicKey", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{xq.class, "sessionId;profilePublicKey", "a", "b"}, this, $$0);
    }

    public UUID c() {
        return this.a;
    }

    public cna d() {
        return this.b;
    }

    public record a(UUID a, cna.a b) {
        public static a a(vw $$0) {
            return new a($$0.n(), new cna.a($$0));
        }

        public static void a(vw $$0, a $$1) {
            $$0.a($$1.a);
            $$1.b.a($$0);
        }

        public xq a(GameProfile $$0, azb $$1) throws cna.b {
            return new xq(this.a, cna.a($$1, $$0.getId(), this.b));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "sessionId;profilePublicKey", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "sessionId;profilePublicKey", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "sessionId;profilePublicKey", "a", "b"}, this, $$0);
        }
    }
}

