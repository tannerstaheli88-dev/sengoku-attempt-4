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
import java.util.List;

public class eue
extends ete {
    public static final MapCodec<eue> a = RecordCodecBuilder.mapCodec($$02 -> eue.a($$02).and($$02.group((App)cya.d.fieldOf("pages").forGetter($$0 -> $$0.b), (App)etd.a(100).forGetter($$0 -> $$0.c))).apply((Applicative)$$02, eue::new));
    private final List<arl<String>> b;
    private final etd c;

    protected eue(List<evc> $$0, List<arl<String>> $$1, etd $$2) {
        super($$0);
        this.b = $$1;
        this.c = $$2;
    }

    @Override
    protected cuq a(cuq $$0, err $$1) {
        $$0.a(kq.I, cya.a, this::a);
        return $$0;
    }

    public cya a(cya $$0) {
        List<arl<String>> $$1 = this.c.a($$0.a(), this.b, 100);
        return $$0.b($$1);
    }

    public etg<eue> b() {
        return eth.O;
    }
}

