/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class dsm
extends Record {
    private final akq<erw> d;
    private final double e;
    private final double f;
    private final cuq g;
    private final Optional<akq<erw>> h;
    private final dse i;
    private final dse.a j;
    static final String a = "config";
    static dsm b = new dsm();
    static Codec<dsm> c = RecordCodecBuilder.create($$0 -> $$0.group((App)akq.a(lu.bc).lenientOptionalFieldOf("loot_table", b.b()).forGetter(dsm::b), (App)Codec.DOUBLE.lenientOptionalFieldOf("activation_range", (Object)b.c()).forGetter(dsm::c), (App)Codec.DOUBLE.lenientOptionalFieldOf("deactivation_range", (Object)b.d()).forGetter(dsm::d), (App)cuq.a("key_item").forGetter(dsm::e), (App)akq.a(lu.bc).lenientOptionalFieldOf("override_loot_table_to_display").forGetter(dsm::f)).apply((Applicative)$$0, dsm::new)).validate(dsm::h);

    private dsm() {
        this(ern.S, 4.0, 4.5, new cuq(cut.yC), Optional.empty(), dse.b, dse.a.a);
    }

    public dsm(akq<erw> $$0, double $$1, double $$2, cuq $$3, Optional<akq<erw>> $$4) {
        this($$0, $$1, $$2, $$3, $$4, b.a(), b.g());
    }

    public dsm(akq<erw> $$0, double $$1, double $$2, cuq $$3, Optional<akq<erw>> $$4, dse $$5, dse.a $$6) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
        this.i = $$5;
        this.j = $$6;
    }

    public dse a() {
        return this.i;
    }

    private DataResult<dsm> h() {
        if (this.e > this.f) {
            return DataResult.error(() -> "Activation range must (" + this.e + ") be less or equal to deactivation range (" + this.f + ")");
        }
        return DataResult.success((Object)this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dsm.class, "lootTable;activationRange;deactivationRange;keyItem;overrideLootTableToDisplay;playerDetector;entitySelector", "d", "e", "f", "g", "h", "i", "j"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dsm.class, "lootTable;activationRange;deactivationRange;keyItem;overrideLootTableToDisplay;playerDetector;entitySelector", "d", "e", "f", "g", "h", "i", "j"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dsm.class, "lootTable;activationRange;deactivationRange;keyItem;overrideLootTableToDisplay;playerDetector;entitySelector", "d", "e", "f", "g", "h", "i", "j"}, this, $$0);
    }

    public akq<erw> b() {
        return this.d;
    }

    public double c() {
        return this.e;
    }

    public double d() {
        return this.f;
    }

    public cuq e() {
        return this.g;
    }

    public Optional<akq<erw>> f() {
        return this.h;
    }

    public dse.a g() {
        return this.j;
    }
}

