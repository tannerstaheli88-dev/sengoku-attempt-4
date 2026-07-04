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

public final class cl
extends Record
implements dw<Integer> {
    private final dh.d c;
    private final dh.d d;
    public static final Codec<cl> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dh.d.d.optionalFieldOf("durability", (Object)dh.d.c).forGetter(cl::b), (App)dh.d.d.optionalFieldOf("damage", (Object)dh.d.c).forGetter(cl::c)).apply((Applicative)$$0, cl::new));

    public cl(dh.d $$0, dh.d $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public kp<Integer> a() {
        return kq.e;
    }

    @Override
    public boolean a(cuq $$0, Integer $$1) {
        if (!this.c.d($$0.o() - $$1)) {
            return false;
        }
        return this.d.d($$1);
    }

    public static cl a(dh.d $$0) {
        return new cl($$0, dh.d.c);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cl.class, "durability;damage", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cl.class, "durability;damage", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cl.class, "durability;damage", "c", "d"}, this, $$0);
    }

    public dh.d b() {
        return this.c;
    }

    public dh.d c() {
        return this.d;
    }
}

