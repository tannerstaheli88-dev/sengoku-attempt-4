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

public class dns
extends djz
implements dfp {
    public static final MapCodec<dns> j = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)cti.q.fieldOf("color").forGetter(dns::b), dns.u()).apply((Applicative)$$0, dns::new));
    private final cti k;

    public MapCodec<dns> a() {
        return j;
    }

    public dns(cti $$0, dtb.d $$1) {
        super($$1);
        this.k = $$0;
        this.k((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)this.E.b()).a(a, false)).a(b, false)).a(c, false)).a(d, false)).a(e, false));
    }

    @Override
    public cti b() {
        return this.k;
    }
}

