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

public class etp
extends ete {
    public static final MapCodec<etp> a = RecordCodecBuilder.mapCodec($$02 -> etp.a($$02).and($$02.group((App)akq.a(lu.bc).fieldOf("name").forGetter($$0 -> $$0.b), (App)Codec.LONG.optionalFieldOf("seed", (Object)0L).forGetter($$0 -> $$0.c), (App)lt.j.s().fieldOf("type").forGetter($$0 -> $$0.d))).apply((Applicative)$$02, etp::new));
    private final akq<erw> b;
    private final long c;
    private final jm<dqj<?>> d;

    private etp(List<evc> $$0, akq<erw> $$1, long $$2, jm<dqj<?>> $$3) {
        super($$0);
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
    }

    public etg<etp> b() {
        return eth.y;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        if ($$0.e()) {
            return $$0;
        }
        $$0.b(kq.af, new cxv(this.b, this.c));
        return $$0;
    }

    @Override
    public void a(erx $$0) {
        super.a($$0);
        if (!$$0.b()) {
            $$0.b("Uses reference to " + String.valueOf(this.b.a()) + ", but references are not allowed");
            return;
        }
        if ($$0.a().a(lu.bc, this.b).isEmpty()) {
            $$0.b("Missing loot table used for container: " + String.valueOf(this.b.a()));
        }
    }

    public static ete.a<?> a(dqj<?> $$0, akq<erw> $$1) {
        return etp.a((List<evc> $$2) -> new etp((List<evc>)$$2, $$1, 0L, (jm<dqj<?>>)$$0.a()));
    }

    public static ete.a<?> a(dqj<?> $$0, akq<erw> $$1, long $$2) {
        return etp.a((List<evc> $$3) -> new etp((List<evc>)$$3, $$1, $$2, (jm<dqj<?>>)$$0.a()));
    }
}

