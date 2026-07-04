/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.Products$P3
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Instance
 *  com.mojang.serialization.codecs.RecordCodecBuilder$Mu
 */
import com.mojang.datafixers.Products;
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.function.BiConsumer;

public abstract class egg {
    public static final Codec<egg> d = lt.W.r().dispatch(egg::a, egh::a);
    protected final bpw e;
    protected final egj f;
    protected final Optional<egd> g;

    protected static <P extends egg> Products.P3<RecordCodecBuilder.Mu<P>, bpw, egj, Optional<egd>> a(RecordCodecBuilder.Instance<P> $$02) {
        return $$02.group((App)bpw.c.fieldOf("trunk_offset_y").forGetter($$0 -> $$0.e), (App)egj.a.fieldOf("root_provider").forGetter($$0 -> $$0.f), (App)egd.a.optionalFieldOf("above_root_placement").forGetter($$0 -> $$0.g));
    }

    public egg(bpw $$0, egj $$1, Optional<egd> $$2) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
    }

    protected abstract egh<?> a();

    public abstract boolean a(ddc var1, BiConsumer<jd, dtc> var2, ayw var3, jd var4, jd var5, efe var6);

    protected boolean a(ddc $$0, jd $$1) {
        return edq.c($$0, $$1);
    }

    protected void a(ddc $$0, BiConsumer<jd, dtc> $$1, ayw $$2, jd $$3, efe $$4) {
        if (!this.a($$0, $$3)) {
            return;
        }
        $$1.accept($$3, this.a($$0, $$3, this.f.a($$2, $$3)));
        if (this.g.isPresent()) {
            egd $$5 = this.g.get();
            jd $$6 = $$3.d();
            if ($$2.i() < $$5.b() && $$0.a($$6, dtb.a::i)) {
                $$1.accept($$6, this.a($$0, $$6, $$5.a().a($$2, $$6)));
            }
        }
    }

    protected dtc a(ddc $$02, jd $$1, dtc $$2) {
        if ($$2.b(dts.C)) {
            boolean $$3 = $$02.b($$1, $$0 -> $$0.a(awk.a));
            return (dtc)$$2.a(dts.C, $$3);
        }
        return $$2;
    }

    public jd a(jd $$0, ayw $$1) {
        return $$0.b(this.e.a($$1));
    }
}

