/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public record grl(akr a, @Nullable String b, @Nullable akr c, @Nullable akr d, a e, boolean f) {
    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{grl.class, "texture;textureUrl;capeTexture;elytraTexture;model;secure", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{grl.class, "texture;textureUrl;capeTexture;elytraTexture;model;secure", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{grl.class, "texture;textureUrl;capeTexture;elytraTexture;model;secure", "a", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a("slim");
        public static final /* enum */ a b = new a("default");
        private final String c;
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0) {
            this.c = $$0;
        }

        public static a a(@Nullable String $$0) {
            if ($$0 == null) {
                return b;
            }
            return switch ($$0) {
                case "slim" -> a;
                default -> b;
            };
        }

        public String a() {
            return this.c;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b};
        }

        static {
            d = grl$a.b();
        }
    }
}

