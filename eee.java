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

public class eee
implements eei {
    public static final Codec<eee> a = RecordCodecBuilder.create($$02 -> $$02.group((App)dtc.b.fieldOf("contents").forGetter($$0 -> $$0.b), (App)dtc.b.fieldOf("rim").forGetter($$0 -> $$0.c), (App)bpw.b(0, 16).fieldOf("size").forGetter($$0 -> $$0.d), (App)bpw.b(0, 16).fieldOf("rim_size").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, eee::new));
    private final dtc b;
    private final dtc c;
    private final bpw d;
    private final bpw e;

    public eee(dtc $$0, dtc $$1, bpw $$2, bpw $$3) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    public dtc a() {
        return this.b;
    }

    public dtc b() {
        return this.c;
    }

    public bpw c() {
        return this.d;
    }

    public bpw d() {
        return this.e;
    }
}

