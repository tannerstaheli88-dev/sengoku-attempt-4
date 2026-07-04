/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.minecraft.report.AbuseReport
 *  com.mojang.authlib.minecraft.report.AbuseReportLimits
 *  com.mojang.authlib.minecraft.report.ReportChatMessage
 *  com.mojang.authlib.minecraft.report.ReportEvidence
 *  com.mojang.authlib.minecraft.report.ReportedEntity
 *  com.mojang.datafixers.util.Either
 *  it.unimi.dsi.fastutil.ints.IntCollection
 *  it.unimi.dsi.fastutil.ints.IntOpenHashSet
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.StringUtils
 */
import com.google.common.collect.Lists;
import com.mojang.authlib.minecraft.report.AbuseReport;
import com.mojang.authlib.minecraft.report.AbuseReportLimits;
import com.mojang.authlib.minecraft.report.ReportChatMessage;
import com.mojang.authlib.minecraft.report.ReportEvidence;
import com.mojang.authlib.minecraft.report.ReportedEntity;
import com.mojang.datafixers.util.Either;
import it.unimi.dsi.fastutil.ints.IntCollection;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;

public class gah
extends gak {
    final IntSet g = new IntOpenHashSet();

    gah(UUID $$0, Instant $$1, UUID $$2) {
        super($$0, $$1, $$2);
    }

    public void a(int $$0, AbuseReportLimits $$1) {
        if (this.g.contains($$0)) {
            this.g.remove($$0);
        } else if (this.g.size() < $$1.maxReportedMessageCount()) {
            this.g.add($$0);
        }
    }

    public gah a() {
        gah $$0 = new gah(this.a, this.b, this.c);
        $$0.g.addAll((IntCollection)this.g);
        $$0.d = this.d;
        $$0.e = this.e;
        $$0.f = this.f;
        return $$0;
    }

    @Override
    public fod a(fod $$0, gao $$1) {
        return new fsl($$0, $$1, this);
    }

    @Override
    public /* synthetic */ gak b() {
        return this.a();
    }

    public static class a
    extends gak.a<gah> {
        public a(gah $$0, AbuseReportLimits $$1) {
            super($$0, $$1);
        }

        public a(UUID $$0, AbuseReportLimits $$1) {
            super(new gah(UUID.randomUUID(), Instant.now(), $$0), $$1);
        }

        public IntSet a() {
            return ((gah)this.a).g;
        }

        public void a(int $$0) {
            ((gah)this.a).a($$0, this.b);
        }

        public boolean b(int $$0) {
            return ((gah)this.a).g.contains($$0);
        }

        @Override
        public boolean b() {
            return StringUtils.isNotEmpty((CharSequence)this.g()) || !this.a().isEmpty() || this.i() != null;
        }

        @Override
        @Nullable
        public gak.b c() {
            if (((gah)this.a).g.isEmpty()) {
                return gak.b.b;
            }
            if (((gah)this.a).g.size() > this.b.maxReportedMessageCount()) {
                return gak.b.c;
            }
            if (((gah)this.a).e == null) {
                return gak.b.a;
            }
            if (((gah)this.a).d.length() > this.b.maxOpinionCommentsLength()) {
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
            String $$2 = Objects.requireNonNull(((gah)this.a).e).a();
            ReportEvidence $$3 = this.b($$0);
            ReportedEntity $$4 = new ReportedEntity(((gah)this.a).c);
            AbuseReport $$5 = AbuseReport.chat((String)((gah)this.a).d, (String)$$2, (ReportEvidence)$$3, (ReportedEntity)$$4, (Instant)((gah)this.a).b);
            return Either.left((Object)new gak.c(((gah)this.a).a, gan.a, $$5));
        }

        private ReportEvidence b(gao $$0) {
            ArrayList $$12 = new ArrayList();
            gai $$22 = new gai(this.b.leadingContextMessageCount());
            $$22.a($$0.b(), (IntCollection)((gah)this.a).g, (int $$1, gad.a $$2) -> $$12.add(this.a($$2, this.b($$1))));
            return new ReportEvidence(Lists.reverse($$12));
        }

        private ReportChatMessage a(gad.a $$0, boolean $$1) {
            xu $$2 = $$0.g().k();
            xs $$3 = $$0.g().m();
            List<ByteBuffer> $$4 = $$3.d().a().stream().map(xl::a).toList();
            ByteBuffer $$5 = x.a($$0.g().l(), xl::a);
            return new ReportChatMessage($$2.b(), $$2.c(), $$2.d(), $$3.b(), $$3.c(), $$4, $$3.a(), $$5, $$1);
        }

        public a d() {
            return new a(((gah)this.a).a(), this.b);
        }
    }
}

