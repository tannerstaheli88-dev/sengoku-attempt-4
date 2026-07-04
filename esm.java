/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.Consumer;

public class esm
extends esj {
    public static final MapCodec<esm> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)awu.a(lu.K).fieldOf("name").forGetter($$0 -> $$0.j), (App)Codec.BOOL.fieldOf("expand").forGetter($$0 -> $$0.k)).and(esm.b($$02)).apply((Applicative)$$02, esm::new));
    private final awu<cul> j;
    private final boolean k;

    private esm(awu<cul> $$0, boolean $$1, int $$2, int $$3, List<evc> $$4, List<etf> $$5) {
        super($$2, $$3, $$4, $$5);
        this.j = $$0;
        this.k = $$1;
    }

    @Override
    public esi a() {
        return esf.f;
    }

    @Override
    public void a(Consumer<cuq> $$0, err $$12) {
        lt.g.c(this.j).forEach($$1 -> $$0.accept(new cuq((jm<cul>)$$1)));
    }

    private boolean a(err $$0, Consumer<esg> $$1) {
        if (this.a($$0)) {
            for (final jm<cul> $$2 : lt.g.c(this.j)) {
                $$1.accept(new esj.c(this){

                    @Override
                    public void a(Consumer<cuq> $$0, err $$1) {
                        $$0.accept(new cuq($$2));
                    }
                });
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean expand(err $$0, Consumer<esg> $$1) {
        if (this.k) {
            return this.a($$0, $$1);
        }
        return super.expand($$0, $$1);
    }

    public static esj.a<?> a(awu<cul> $$0) {
        return esm.a((int $$1, int $$2, List<evc> $$3, List<etf> $$4) -> new esm($$0, false, $$1, $$2, $$3, $$4));
    }

    public static esj.a<?> b(awu<cul> $$0) {
        return esm.a((int $$1, int $$2, List<evc> $$3, List<etf> $$4) -> new esm($$0, true, $$1, $$2, $$3, $$4));
    }
}

