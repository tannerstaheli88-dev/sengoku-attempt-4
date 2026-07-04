/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class cxa
extends Record {
    private final akr e;
    private final jm<cul> f;
    private final wz g;
    private final boolean h;
    public static final Codec<cxa> a = RecordCodecBuilder.create($$0 -> $$0.group((App)akr.a.fieldOf("asset_id").forGetter(cxa::a), (App)ako.a(lu.K).fieldOf("template_item").forGetter(cxa::b), (App)xb.a.fieldOf("description").forGetter(cxa::c), (App)Codec.BOOL.fieldOf("decal").orElse((Object)false).forGetter(cxa::d)).apply((Applicative)$$0, cxa::new));
    public static final yx<wk, cxa> b = yx.a(akr.b, cxa::a, yv.b(lu.K), cxa::b, xb.b, cxa::c, yv.b, cxa::d, cxa::new);
    public static final Codec<jm<cxa>> c = akn.a(lu.aX, a);
    public static final yx<wk, jm<cxa>> d = yv.a(lu.aX, b);

    public cxa(akr $$0, jm<cul> $$1, wz $$2, boolean $$3) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
        this.h = $$3;
    }

    public wz a(jm<cwy> $$0) {
        return this.g.f().c($$0.a().e().a());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxa.class, "assetId;templateItem;description;decal", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxa.class, "assetId;templateItem;description;decal", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxa.class, "assetId;templateItem;description;decal", "e", "f", "g", "h"}, this, $$0);
    }

    public akr a() {
        return this.e;
    }

    public jm<cul> b() {
        return this.f;
    }

    public wz c() {
        return this.g;
    }

    public boolean d() {
        return this.h;
    }
}

