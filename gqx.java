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
import java.util.Optional;
import org.slf4j.Logger;

public class gqx
implements gqp {
    private static final Logger c = LogUtils.getLogger();
    public static final MapCodec<gqx> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)akr.a.fieldOf("resource").forGetter($$0 -> $$0.d), (App)akr.a.optionalFieldOf("sprite").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, gqx::new));
    private final akr d;
    private final Optional<akr> e;

    public gqx(akr $$0, Optional<akr> $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    @Override
    public void a(aue $$0, gqp.a $$1) {
        akr $$2 = a.a(this.d);
        Optional<auc> $$3 = $$0.getResource($$2);
        if ($$3.isPresent()) {
            $$1.a(this.e.orElse(this.d), $$3.get());
        } else {
            c.warn("Missing sprite: {}", (Object)$$2);
        }
    }

    @Override
    public gqr a() {
        return gqs.a;
    }
}

