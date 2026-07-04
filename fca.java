/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Locale;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public interface fca {
    public static final wz a = wz.c("mco.errorMessage.noDetails");
    public static final Logger b = LogUtils.getLogger();

    public int a();

    public wz b();

    public String c();

    public static fca a(int $$0, String $$1) {
        if ($$0 == 429) {
            return fca$b.c;
        }
        if (Strings.isNullOrEmpty((String)$$1)) {
            return fca$b.b($$0);
        }
        try {
            JsonObject $$2 = JsonParser.parseString((String)$$1).getAsJsonObject();
            String $$3 = aye.a($$2, "reason", null);
            String $$4 = aye.a($$2, "errorMsg", null);
            int $$5 = aye.a($$2, "errorCode", -1);
            if ($$4 != null || $$3 != null || $$5 != -1) {
                return new c($$0, $$5 != -1 ? $$5 : $$0, $$3, $$4);
            }
        }
        catch (Exception $$6) {
            b.error("Could not parse RealmsError", (Throwable)$$6);
        }
        return new d($$0, $$1);
    }

    public static final class b
    extends Record
    implements fca {
        private final int e;
        @Nullable
        private final wz f;
        public static final b c = new b(429, wz.c("mco.errorMessage.serviceBusy"));
        public static final wz d = wz.c("mco.errorMessage.retry");

        public b(int $$0, @Nullable wz $$1) {
            this.e = $$0;
            this.f = $$1;
        }

        public static b a(String $$0) {
            return new b(500, wz.a("mco.errorMessage.realmsService.unknownCompatibility", new Object[]{$$0}));
        }

        public static b a(fdi $$0) {
            return new b(500, wz.a("mco.errorMessage.realmsService.connectivity", new Object[]{$$0.getMessage()}));
        }

        public static b a(int $$0) {
            return new b($$0, d);
        }

        public static b b(int $$0) {
            return new b($$0, null);
        }

        @Override
        public int a() {
            return this.e;
        }

        @Override
        public wz b() {
            return this.f != null ? this.f : a;
        }

        @Override
        public String c() {
            if (this.f != null) {
                return String.format(Locale.ROOT, "Realms service error (%d) with message '%s'", this.e, this.f.getString());
            }
            return String.format(Locale.ROOT, "Realms service error (%d) with no payload", this.e);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "httpCode;payload", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "httpCode;payload", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "httpCode;payload", "e", "f"}, this, $$0);
        }

        public int d() {
            return this.e;
        }

        @Nullable
        public wz e() {
            return this.f;
        }
    }

    public record c(int c, int d, @Nullable String e, @Nullable String f) implements fca
    {
        private final int c;
        private final int d;
        @Nullable
        private final String e;
        @Nullable
        private final String f;

        @Override
        public int a() {
            return this.d;
        }

        @Override
        public wz b() {
            String $$1;
            String $$0 = "mco.errorMessage." + this.d;
            if (grr.a($$0)) {
                return wz.c($$0);
            }
            if (this.e != null && grr.a($$1 = "mco.errorReason." + this.e)) {
                return wz.c($$1);
            }
            return this.f != null ? wz.b(this.f) : a;
        }

        @Override
        public String c() {
            return String.format(Locale.ROOT, "Realms service error (%d/%d/%s) with message '%s'", this.c, this.d, this.e, this.f);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "httpCode;code;reason;message", "c", "d", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "httpCode;code;reason;message", "c", "d", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "httpCode;code;reason;message", "c", "d", "e", "f"}, this, $$0);
        }

        public int d() {
            return this.c;
        }

        public int e() {
            return this.d;
        }

        @Nullable
        public String f() {
            return this.e;
        }

        @Nullable
        public String g() {
            return this.f;
        }
    }

    public record d(int c, String d) implements fca
    {
        private final int c;
        private final String d;

        @Override
        public int a() {
            return this.c;
        }

        @Override
        public wz b() {
            return wz.b(this.d);
        }

        @Override
        public String c() {
            return String.format(Locale.ROOT, "Realms service error (%d) with raw payload '%s'", this.c, this.d);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "httpCode;payload", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "httpCode;payload", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "httpCode;payload", "c", "d"}, this, $$0);
        }

        public int d() {
            return this.c;
        }

        public String e() {
            return this.d;
        }
    }

    public record a(String d) implements fca
    {
        public static final int c = 401;

        @Override
        public int a() {
            return 401;
        }

        @Override
        public wz b() {
            return wz.b(this.d);
        }

        @Override
        public String c() {
            return String.format(Locale.ROOT, "Realms authentication error with message '%s'", this.d);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "message", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "message", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "message", "d"}, this, $$0);
        }
    }
}

