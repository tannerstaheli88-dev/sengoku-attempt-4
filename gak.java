/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.report.AbuseReport
 *  com.mojang.authlib.minecraft.report.AbuseReportLimits
 *  com.mojang.datafixers.util.Either
 *  javax.annotation.Nullable
 */
import com.mojang.authlib.minecraft.report.AbuseReport;
import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.datafixers.util.Either;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import java.util.UUID;
import javax.annotation.Nullable;

public abstract class gak {
    protected final UUID a;
    protected final Instant b;
    protected final UUID c;
    protected String d = "";
    @Nullable
    protected gam e;
    protected boolean f;

    public gak(UUID $$0, Instant $$1, UUID $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
    }

    public boolean a(UUID $$0) {
        return $$0.equals(this.c);
    }

    public abstract gak b();

    public abstract fod a(fod var1, gao var2);

    public static final class b
    extends Record {
        private final wz f;
        public static final b a = new b(wz.c("gui.abuseReport.send.no_reason"));
        public static final b b = new b(wz.c("gui.chatReport.send.no_reported_messages"));
        public static final b c = new b(wz.c("gui.chatReport.send.too_many_messages"));
        public static final b d = new b(wz.c("gui.abuseReport.send.comment_too_long"));
        public static final b e = new b(wz.c("gui.abuseReport.send.not_attested"));

        public b(wz $$0) {
            this.f = $$0;
        }

        public fjx a() {
            return fjx.a(this.f);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "message", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "message", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "message", "f"}, this, $$0);
        }

        public wz b() {
            return this.f;
        }
    }

    public record c(UUID a, gan b, AbuseReport c) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "id;reportType;report", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "id;reportType;report", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "id;reportType;report", "a", "b", "c"}, this, $$0);
        }
    }

    public static abstract class a<R extends gak> {
        protected final R a;
        protected final AbuseReportLimits b;

        protected a(R $$0, AbuseReportLimits $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        public R e() {
            return this.a;
        }

        public UUID f() {
            return ((gak)this.a).c;
        }

        public String g() {
            return ((gak)this.a).d;
        }

        public boolean h() {
            return ((gak)this.e()).f;
        }

        public void a(String $$0) {
            ((gak)this.a).d = $$0;
        }

        @Nullable
        public gam i() {
            return ((gak)this.a).e;
        }

        public void a(gam $$0) {
            ((gak)this.a).e = $$0;
        }

        public void a(boolean $$0) {
            ((gak)this.a).f = $$0;
        }

        public abstract boolean b();

        @Nullable
        public b c() {
            if (!((gak)this.e()).f) {
                return gak$b.e;
            }
            return null;
        }

        public abstract Either<c, b> a(gao var1);
    }
}

