/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.slf4j.Logger;

public record eut(akq<evc> b) implements evc
{
    private final akq<evc> b;
    private static final Logger c = LogUtils.getLogger();
    public static final MapCodec<eut> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akq.a(lu.be).fieldOf("name").forGetter(eut::c)).apply((Applicative)$$0, eut::new));

    @Override
    public evd b() {
        return eve.p;
    }

    @Override
    public void a(erx $$0) {
        if (!$$0.b()) {
            $$0.b("Uses reference to " + String.valueOf(this.b.a()) + ", but references are not allowed");
            return;
        }
        if ($$0.a(this.b)) {
            $$0.b("Condition " + String.valueOf(this.b.a()) + " is recursively called");
            return;
        }
        evc.super.a($$0);
        $$0.a().a(lu.be, this.b).ifPresentOrElse($$1 -> ((evc)$$1.a()).a($$0.a(".{" + String.valueOf(this.b.a()) + "}", this.b)), () -> $$0.b("Unknown condition table called " + String.valueOf(this.b.a())));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(err $$0) {
        evc $$1 = $$0.a().a(lu.be, this.b).map(jm.c::a).orElse(null);
        if ($$1 == null) {
            c.warn("Tried using unknown condition table called {}", (Object)this.b.a());
            return false;
        }
        err.c<evc> $$2 = err.a($$1);
        if ($$0.b($$2)) {
            try {
                boolean bl2 = $$1.test($$0);
                return bl2;
            }
            finally {
                $$0.c($$2);
            }
        }
        c.warn("Detected infinite loop in loot tables");
        return false;
    }

    public static evc.a a(akq<evc> $$0) {
        return () -> new eut($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eut.class, "name", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eut.class, "name", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eut.class, "name", "b"}, this, $$0);
    }

    public akq<evc> c() {
        return this.b;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }
}

