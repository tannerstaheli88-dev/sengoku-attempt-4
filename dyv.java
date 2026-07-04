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
import java.util.List;

public class dyv {
    public final egj a;
    public final egj b;
    public final egj c;
    public final egj d;
    public final egj e;
    public final List<dtc> f;
    public final awu<dfy> g;
    public final awu<dfy> h;
    public static final Codec<dyv> i = RecordCodecBuilder.create($$02 -> $$02.group((App)egj.a.fieldOf("filling_provider").forGetter($$0 -> $$0.a), (App)egj.a.fieldOf("inner_layer_provider").forGetter($$0 -> $$0.b), (App)egj.a.fieldOf("alternate_inner_layer_provider").forGetter($$0 -> $$0.c), (App)egj.a.fieldOf("middle_layer_provider").forGetter($$0 -> $$0.d), (App)egj.a.fieldOf("outer_layer_provider").forGetter($$0 -> $$0.e), (App)axw.a(dtc.b.listOf()).fieldOf("inner_placements").forGetter($$0 -> $$0.f), (App)awu.b(lu.f).fieldOf("cannot_replace").forGetter($$0 -> $$0.g), (App)awu.b(lu.f).fieldOf("invalid_blocks").forGetter($$0 -> $$0.h)).apply((Applicative)$$02, dyv::new));

    public dyv(egj $$0, egj $$1, egj $$2, egj $$3, egj $$4, List<dtc> $$5, awu<dfy> $$6, awu<dfy> $$7) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
        this.e = $$4;
        this.f = $$5;
        this.g = $$6;
        this.h = $$7;
    }
}

