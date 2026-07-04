/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;

public record ewb(akr b, fl.g c) implements evy
{
    private final akr b;
    private final fl.g c;
    public static final MapCodec<ewb> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akr.a.fieldOf("storage").forGetter(ewb::c), (App)fl.g.a.fieldOf("path").forGetter(ewb::d)).apply((Applicative)$$0, ewb::new));

    @Override
    public evx b() {
        return evz.f;
    }

    private Optional<ur> c(err $$0) {
        ub $$1 = $$0.d().o().aL().a(this.b);
        try {
            uy uy2;
            List<uy> $$2 = this.c.a($$1);
            if ($$2.size() == 1 && (uy2 = $$2.get(0)) instanceof ur) {
                ur $$3 = (ur)uy2;
                return Optional.of($$3);
            }
        }
        catch (CommandSyntaxException commandSyntaxException) {
            // empty catch block
        }
        return Optional.empty();
    }

    @Override
    public float b(err $$0) {
        return this.c($$0).map(ur::k).orElse(Float.valueOf(0.0f)).floatValue();
    }

    @Override
    public int a(err $$0) {
        return this.c($$0).map(ur::g).orElse(0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ewb.class, "storage;path", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ewb.class, "storage;path", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ewb.class, "storage;path", "b", "c"}, this, $$0);
    }

    public akr c() {
        return this.b;
    }

    public fl.g d() {
        return this.c;
    }
}

