/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Ints
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.primitives.Ints;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.security.SignatureException;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;

public record xp(xu d, @Nullable xl e, xs f, @Nullable wz g, xd h) {
    private final xu d;
    @Nullable
    private final xl e;
    private final xs f;
    @Nullable
    private final wz g;
    private final xd h;
    public static final MapCodec<xp> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)xu.a.fieldOf("link").forGetter(xp::k), (App)xl.a.optionalFieldOf("signature").forGetter($$0 -> Optional.ofNullable($$0.e)), (App)xs.a.forGetter(xp::m), (App)xb.a.optionalFieldOf("unsigned_content").forGetter($$0 -> Optional.ofNullable($$0.g)), (App)xd.a.optionalFieldOf("filter_mask", (Object)xd.c).forGetter(xp::o)).apply((Applicative)$$02, ($$0, $$1, $$2, $$3, $$4) -> new xp((xu)$$0, $$1.orElse(null), (xs)$$2, $$3.orElse(null), (xd)$$4)));
    private static final UUID i = ad.e;
    public static final Duration b = Duration.ofMinutes(5L);
    public static final Duration c = b.plus(Duration.ofMinutes(2L));

    public static xp a(String $$0) {
        return xp.a(i, $$0);
    }

    public static xp a(UUID $$0, String $$1) {
        xs $$2 = xs.a($$1);
        xu $$3 = xu.a($$0);
        return new xp($$3, null, $$2, null, xd.c);
    }

    public xp a(wz $$0) {
        wz $$1 = !$$0.equals(wz.b(this.c())) ? $$0 : null;
        return new xp(this.d, this.e, this.f, $$1, this.h);
    }

    public xp a() {
        if (this.g != null) {
            return new xp(this.d, this.e, this.f, null, this.h);
        }
        return this;
    }

    public xp a(xd $$0) {
        if (this.h.equals($$0)) {
            return this;
        }
        return new xp(this.d, this.e, this.f, this.g, $$0);
    }

    public xp a(boolean $$0) {
        return this.a($$0 ? this.h : xd.c);
    }

    public xp b() {
        xs $$0 = xs.a(this.c());
        xu $$1 = xu.a(this.g());
        return new xp($$1, null, $$0, this.g, this.h);
    }

    public static void a(aza.a $$0, xu $$1, xs $$2) throws SignatureException {
        $$0.update(Ints.toByteArray((int)1));
        $$1.a($$0);
        $$2.a($$0);
    }

    public boolean a(azb $$02) {
        return this.e != null && this.e.a($$02, $$0 -> xp.a($$0, this.d, this.f));
    }

    public String c() {
        return this.f.a();
    }

    public wz d() {
        return Objects.requireNonNullElseGet(this.g, () -> wz.b(this.c()));
    }

    public Instant e() {
        return this.f.b();
    }

    public long f() {
        return this.f.c();
    }

    public boolean a(Instant $$0) {
        return $$0.isAfter(this.e().plus(b));
    }

    public boolean b(Instant $$0) {
        return $$0.isAfter(this.e().plus(c));
    }

    public UUID g() {
        return this.d.c();
    }

    public boolean h() {
        return this.g().equals(i);
    }

    public boolean i() {
        return this.e != null;
    }

    public boolean a(UUID $$0) {
        return this.i() && this.d.c().equals($$0);
    }

    public boolean j() {
        return this.h.b();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{xp.class, "link;signature;signedBody;unsignedContent;filterMask", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{xp.class, "link;signature;signedBody;unsignedContent;filterMask", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{xp.class, "link;signature;signedBody;unsignedContent;filterMask", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public xu k() {
        return this.d;
    }

    @Nullable
    public xl l() {
        return this.e;
    }

    public xs m() {
        return this.f;
    }

    @Nullable
    public wz n() {
        return this.g;
    }

    public xd o() {
        return this.h;
    }
}

