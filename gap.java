/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.report.AbuseReport
 *  com.mojang.authlib.minecraft.report.AbuseReportLimits
 *  com.mojang.authlib.minecraft.report.ReportedEntity
 *  com.mojang.datafixers.util.Either
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.StringUtils
 */
import com.mojang.authlib.minecraft.report.AbuseReport;
import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.authlib.minecraft.report.ReportedEntity;
import com.mojang.datafixers.util.Either;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;

public class gap
extends gak {
    final Supplier<grl> g;

    gap(UUID $$0, Instant $$1, UUID $$2, Supplier<grl> $$3) {
        super($$0, $$1, $$2);
        this.g = $$3;
    }

    public Supplier<grl> a() {
        return this.g;
    }

    public gap c() {
        gap $$0 = new gap(this.a, this.b, this.c, this.g);
        $$0.d = this.d;
        $$0.e = this.e;
        $$0.f = this.f;
        return $$0;
    }

    @Override
    public fod a(fod $$0, gao $$1) {
        return new fsr($$0, $$1, this);
    }

    @Override
    public /* synthetic */ gak b() {
        return this.c();
    }

    public static class a
    extends gak.a<gap> {
        public a(gap $$0, AbuseReportLimits $$1) {
            super($$0, $$1);
        }

        public a(UUID $$0, Supplier<grl> $$1, AbuseReportLimits $$2) {
            super(new gap(UUID.randomUUID(), Instant.now(), $$0, $$1), $$2);
        }

        @Override
        public boolean b() {
            return StringUtils.isNotEmpty((CharSequence)this.g()) || this.i() != null;
        }

        @Override
        @Nullable
        public gak.b c() {
            if (((gap)this.a).e == null) {
                return gak.b.a;
            }
            if (((gap)this.a).d.length() > this.b.maxOpinionCommentsLength()) {
                return gak.b.d;
            }
            return super.c();
        }

        @Override
        public Either<gak.c, gak.b> a(gao $$0) {
            gak.b $$1 = this.c();
            if ($$1 != null) {
                return Either.right((Object)$$1);
            }
            String $$2 = Objects.requireNonNull(((gap)this.a).e).a();
            ReportedEntity $$3 = new ReportedEntity(((gap)this.a).c);
            grl $$4 = ((gap)this.a).g.get();
            String $$5 = $$4.b();
            AbuseReport $$6 = AbuseReport.skin((String)((gap)this.a).d, (String)$$2, (String)$$5, (ReportedEntity)$$3, (Instant)((gap)this.a).b);
            return Either.left((Object)new gak.c(((gap)this.a).a, gan.b, $$6));
        }
    }
}

