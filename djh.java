/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class djh
extends dju {
    public static final MapCodec<djh> a = djh.b(djh::new);

    public MapCodec<djh> a() {
        return a;
    }

    public djh(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{aE});
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(aE, $$0.g().g());
    }
}

