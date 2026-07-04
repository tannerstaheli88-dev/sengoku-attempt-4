/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class dii
extends dfy {
    public static final MapCodec<dii> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)bpw.b(0, 10).fieldOf("experience").forGetter($$0 -> $$0.b), dii.u()).apply((Applicative)$$02, dii::new));
    private final bpw b;

    public MapCodec<? extends dii> a() {
        return a;
    }

    public dii(bpw $$0, dtb.d $$1) {
        super($$1);
        this.b = $$0;
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, cuq $$3, boolean $$4) {
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$4) {
            this.a($$1, $$2, $$3, this.b);
        }
    }
}

