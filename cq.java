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
import java.util.Optional;

public record cq(Optional<jq<cuv>> c) implements dw<cuu>
{
    public static final Codec<cq> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kb.a(lu.L).optionalFieldOf("song").forGetter(cq::c)).apply((Applicative)$$0, cq::new));

    @Override
    public kp<cuu> a() {
        return kq.R;
    }

    @Override
    public boolean a(cuq $$0, cuu $$1) {
        if (this.c.isPresent()) {
            boolean $$2 = false;
            for (jm jm2 : this.c.get()) {
                Optional $$4 = jm2.e();
                if ($$4.isEmpty() || $$4.get() != $$1.a().c()) continue;
                $$2 = true;
                break;
            }
            return $$2;
        }
        return true;
    }

    public static cq b() {
        return new cq(Optional.empty());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cq.class, "song", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cq.class, "song", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cq.class, "song", "c"}, this, $$0);
    }
}

