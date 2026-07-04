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

public final class ehr
extends Record {
    private final jm<cul> c;
    private final eht d;
    public static final Codec<ehr> a = RecordCodecBuilder.create($$02 -> $$02.group((App)ako.a(lu.K).fieldOf("display").forGetter($$0 -> $$0.c), (App)eht.a.fieldOf("settings").forGetter($$0 -> $$0.d)).apply((Applicative)$$02, ehr::new));
    public static final Codec<jm<ehr>> b = akn.a(lu.aN, a);

    public ehr(jm<cul> $$0, eht $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ehr.class, "displayItem;settings", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ehr.class, "displayItem;settings", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ehr.class, "displayItem;settings", "c", "d"}, this, $$0);
    }

    public jm<cul> a() {
        return this.c;
    }

    public eht b() {
        return this.d;
    }
}

