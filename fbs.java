/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fbs {
    private static final Logger a = LogUtils.getLogger();
    @Nullable
    private static CompletableFuture<a> b;

    public static CompletableFuture<a> a() {
        if (b == null || fbs.a(b)) {
            b = fbs.b();
        }
        return b;
    }

    private static boolean a(CompletableFuture<a> $$0) {
        a $$1 = $$0.getNow(null);
        return $$1 != null && $$1.b() != null;
    }

    private static CompletableFuture<a> b() {
        fhb $$0 = fgo.Q().X();
        if ($$0.g() != fhb.a.c) {
            return CompletableFuture.completedFuture(new a(fbs$b.d));
        }
        return CompletableFuture.supplyAsync(() -> {
            fby $$0 = fby.a();
            try {
                if ($$0.g() != fby.a.a) {
                    return new a(fbs$b.b);
                }
                if (!$$0.f()) {
                    return new a(fbs$b.c);
                }
                return new a(fbs$b.a);
            }
            catch (fdj $$1) {
                a.error("Couldn't connect to realms", (Throwable)$$1);
                if ($$1.a.a() == 401) {
                    return new a(fbs$b.d);
                }
                return new a($$1);
            }
        }, ad.h());
    }

    public record a(b a, @Nullable fdj b) {
        public a(b $$0) {
            this($$0, null);
        }

        public a(fdj $$0) {
            this(fbs$b.e, $$0);
        }

        @Nullable
        public fod a(fod $$0) {
            return switch (this.a.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> null;
                case 1 -> new fdw($$0);
                case 2 -> new feg($$0);
                case 3 -> new feb(wz.c("mco.error.invalid.session.title"), wz.c("mco.error.invalid.session.message"), $$0);
                case 4 -> new feb(Objects.requireNonNull(this.b), $$0);
            };
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "type;exception", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "type;exception", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "type;exception", "a", "b"}, this, $$0);
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b();
        public static final /* enum */ b b = new b();
        public static final /* enum */ b c = new b();
        public static final /* enum */ b d = new b();
        public static final /* enum */ b e = new b();
        private static final /* synthetic */ b[] f;

        public static b[] values() {
            return (b[])f.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, e};
        }

        static {
            f = fbs$b.a();
        }
    }
}

