/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.util.UndashedUuid
 *  javax.annotation.Nullable
 */
import com.mojang.util.UndashedUuid;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public class fhb {
    private final String a;
    private final UUID b;
    private final String c;
    private final Optional<String> d;
    private final Optional<String> e;
    private final a f;

    public fhb(String $$0, UUID $$1, String $$2, Optional<String> $$3, Optional<String> $$4, a $$5) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
        this.e = $$4;
        this.f = $$5;
    }

    public String a() {
        return "token:" + this.c + ":" + UndashedUuid.toString((UUID)this.b);
    }

    public UUID b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return this.c;
    }

    public Optional<String> e() {
        return this.e;
    }

    public Optional<String> f() {
        return this.d;
    }

    public a g() {
        return this.f;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a("legacy");
        public static final /* enum */ a b = new a("mojang");
        public static final /* enum */ a c = new a("msa");
        private static final Map<String, a> d;
        private final String e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0) {
            this.e = $$0;
        }

        @Nullable
        public static a a(String $$0) {
            return d.get($$0.toLowerCase(Locale.ROOT));
        }

        public String a() {
            return this.e;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b, c};
        }

        static {
            f = fhb$a.b();
            d = Arrays.stream(fhb$a.values()).collect(Collectors.toMap($$0 -> $$0.e, Function.identity()));
        }
    }
}

