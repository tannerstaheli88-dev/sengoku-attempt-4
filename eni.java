/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import javax.annotation.Nullable;

public class eni {
    public static final eoa a = eoa.a;
    public static final Codec<eni> b = RecordCodecBuilder.create($$02 -> $$02.group((App)enn.c.fieldOf("input_predicate").forGetter($$0 -> $$0.c), (App)enn.c.fieldOf("location_predicate").forGetter($$0 -> $$0.d), (App)eng.c.lenientOptionalFieldOf("position_predicate", (Object)enf.b).forGetter($$0 -> $$0.e), (App)dtc.b.fieldOf("output_state").forGetter($$0 -> $$0.f), (App)eob.c.lenientOptionalFieldOf("block_entity_modifier", (Object)a).forGetter($$0 -> $$0.g)).apply((Applicative)$$02, eni::new));
    private final enn c;
    private final enn d;
    private final eng e;
    private final dtc f;
    private final eob g;

    public eni(enn $$0, enn $$1, dtc $$2) {
        this($$0, $$1, enf.b, $$2);
    }

    public eni(enn $$0, enn $$1, eng $$2, dtc $$3) {
        this($$0, $$1, $$2, $$3, a);
    }

    public eni(enn $$0, enn $$1, eng $$2, dtc $$3, eob $$4) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
    }

    public boolean a(dtc $$0, dtc $$1, jd $$2, jd $$3, jd $$4, ayw $$5) {
        return this.c.a($$0, $$5) && this.d.a($$1, $$5) && this.e.a($$2, $$3, $$4, $$5);
    }

    public dtc a() {
        return this.f;
    }

    @Nullable
    public ub a(ayw $$0, @Nullable ub $$1) {
        return this.g.a($$0, $$1);
    }
}

