/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import org.slf4j.Logger;

public class eta
extends ete {
    private static final Logger b = LogUtils.getLogger();
    public static final MapCodec<eta> a = RecordCodecBuilder.mapCodec($$02 -> eta.a($$02).and((App)akq.a(lu.bd).fieldOf("name").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, eta::new));
    private final akq<etf> c;

    private eta(List<evc> $$0, akq<etf> $$1) {
        super($$0);
        this.c = $$1;
    }

    public etg<eta> b() {
        return eth.H;
    }

    @Override
    public void a(erx $$0) {
        if (!$$0.b()) {
            $$0.b("Uses reference to " + String.valueOf(this.c.a()) + ", but references are not allowed");
            return;
        }
        if ($$0.a(this.c)) {
            $$0.b("Function " + String.valueOf(this.c.a()) + " is recursively called");
            return;
        }
        super.a($$0);
        $$0.a().a(lu.bd, this.c).ifPresentOrElse($$1 -> ((etf)$$1.a()).a($$0.a(".{" + String.valueOf(this.c.a()) + "}", this.c)), () -> $$0.b("Unknown function table called " + String.valueOf(this.c.a())));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    protected cuq a(cuq $$0, err $$1) {
        etf $$2 = $$1.a().a(lu.bd, this.c).map(jm::a).orElse(null);
        if ($$2 == null) {
            b.warn("Unknown function: {}", (Object)this.c.a());
            return $$0;
        }
        err.c<etf> $$3 = err.a($$2);
        if ($$1.b($$3)) {
            try {
                cuq cuq2 = (cuq)$$2.apply($$0, $$1);
                return cuq2;
            }
            finally {
                $$1.c($$3);
            }
        }
        b.warn("Detected infinite loop in loot tables");
        return $$0;
    }

    public static ete.a<?> a(akq<etf> $$0) {
        return eta.a((List<evc> $$1) -> new eta((List<evc>)$$1, $$0));
    }
}

