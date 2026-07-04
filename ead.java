/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;
import java.util.List;

class ead
extends eah {
    public static final MapCodec<ead> a = ead.a(ead::new);

    public ead(List<eaf> $$0) {
        super($$0);
    }

    public boolean a(dds $$0, jd $$1) {
        for (eaf $$2 : this.e) {
            if ($$2.test($$0, $$1)) continue;
            return false;
        }
        return true;
    }

    @Override
    public eag<?> a() {
        return eag.j;
    }

    @Override
    public /* synthetic */ boolean test(Object object, Object object2) {
        return this.a((dds)object, (jd)object2);
    }
}

