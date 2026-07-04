/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Collection;
import java.util.Optional;
import javax.annotation.Nullable;

public class egp
extends egj {
    public static final MapCodec<egp> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)egj.a.fieldOf("source").forGetter($$0 -> $$0.c), (App)Codec.STRING.fieldOf("property").forGetter($$0 -> $$0.d), (App)bpw.c.fieldOf("values").forGetter($$0 -> $$0.f)).apply((Applicative)$$02, egp::new));
    private final egj c;
    private final String d;
    @Nullable
    private duc e;
    private final bpw f;

    public egp(egj $$0, duc $$1, bpw $$2) {
        this.c = $$0;
        this.e = $$1;
        this.d = $$1.f();
        this.f = $$2;
        Collection<Integer> $$3 = $$1.a();
        for (int $$4 = $$2.a(); $$4 <= $$2.b(); ++$$4) {
            if ($$3.contains($$4)) continue;
            throw new IllegalArgumentException("Property value out of range: " + $$1.f() + ": " + $$4);
        }
    }

    public egp(egj $$0, String $$1, bpw $$2) {
        this.c = $$0;
        this.d = $$1;
        this.f = $$2;
    }

    @Override
    protected egk<?> a() {
        return egk.g;
    }

    @Override
    public dtc a(ayw $$0, jd $$1) {
        dtc $$2 = this.c.a($$0, $$1);
        if (this.e == null || !$$2.b(this.e)) {
            duc $$3 = egp.a($$2, this.d);
            if ($$3 == null) {
                return $$2;
            }
            this.e = $$3;
        }
        return (dtc)$$2.a(this.e, this.f.a($$0));
    }

    @Nullable
    private static duc a(dtc $$02, String $$12) {
        Collection<duf<?>> $$2 = $$02.B();
        Optional<duc> $$3 = $$2.stream().filter($$1 -> $$1.f().equals($$12)).filter($$0 -> $$0 instanceof duc).map($$0 -> (duc)$$0).findAny();
        return $$3.orElse(null);
    }
}

