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

public class dhg
extends diu {
    public static final MapCodec<dhg> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)axh.a.fieldOf("falling_dust_color").forGetter($$0 -> $$0.b), dhg.u()).apply((Applicative)$$02, dhg::new));
    private final axh b;

    public MapCodec<dhg> a() {
        return a;
    }

    public dhg(axh $$0, dtb.d $$1) {
        super($$1);
        this.b = $$0;
    }

    @Override
    public int b(dtc $$0, dcc $$1, jd $$2) {
        return this.b.a();
    }
}

