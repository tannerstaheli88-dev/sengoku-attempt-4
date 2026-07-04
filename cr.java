/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class cr
extends Record
implements dw<cwu> {
    private final jq<cws> c;
    public static final Codec<cr> a = kb.a(lu.ad).xmap(cr::new, cr::b);

    public cr(jq<cws> $$0) {
        this.c = $$0;
    }

    @Override
    public kp<cwu> a() {
        return kq.G;
    }

    @Override
    public boolean a(cuq $$0, cwu $$1) {
        Optional<jm<cws>> $$2 = $$1.e();
        return !$$2.isEmpty() && this.c.a($$2.get());
    }

    public static ct a(jq<cws> $$0) {
        return new cr($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cr.class, "potions", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cr.class, "potions", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cr.class, "potions", "c"}, this, $$0);
    }

    public jq<cws> b() {
        return this.c;
    }
}

