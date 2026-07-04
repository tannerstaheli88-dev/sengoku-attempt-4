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

public final class brm
extends Record {
    private final String d;
    private final brj e;
    private final float f;
    private final bri g;
    private final bro h;
    public static final Codec<brm> a = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.STRING.fieldOf("message_id").forGetter(brm::a), (App)brj.d.fieldOf("scaling").forGetter(brm::b), (App)Codec.FLOAT.fieldOf("exhaustion").forGetter(brm::c), (App)bri.g.optionalFieldOf("effects", (Object)bri.a).forGetter(brm::d), (App)bro.d.optionalFieldOf("death_message_type", (Object)bro.a).forGetter(brm::e)).apply((Applicative)$$0, brm::new));
    public static final Codec<jm<brm>> b = ako.a(lu.s);
    public static final yx<wk, jm<brm>> c = yv.b(lu.s);

    public brm(String $$0, brj $$1, float $$2) {
        this($$0, $$1, $$2, bri.a, bro.a);
    }

    public brm(String $$0, brj $$1, float $$2, bri $$3) {
        this($$0, $$1, $$2, $$3, bro.a);
    }

    public brm(String $$0, float $$1, bri $$2) {
        this($$0, brj.b, $$1, $$2);
    }

    public brm(String $$0, float $$1) {
        this($$0, brj.b, $$1);
    }

    public brm(String $$0, brj $$1, float $$2, bri $$3, bro $$4) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{brm.class, "msgId;scaling;exhaustion;effects;deathMessageType", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{brm.class, "msgId;scaling;exhaustion;effects;deathMessageType", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{brm.class, "msgId;scaling;exhaustion;effects;deathMessageType", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public String a() {
        return this.d;
    }

    public brj b() {
        return this.e;
    }

    public float c() {
        return this.f;
    }

    public bri d() {
        return this.g;
    }

    public bro e() {
        return this.h;
    }
}

