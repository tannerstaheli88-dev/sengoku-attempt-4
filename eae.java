/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;
import java.util.List;

class eae
extends eah {
    public static final MapCodec<eae> a = eae.a(eae::new);

    public eae(List<eaf> $$0) {
        super($$0);
    }

    public boolean a(dds $$0, jd $$1) {
        for (eaf $$2 : this.e) {
            if (!$$2.test($$0, $$1)) continue;
            return true;
        }
        return false;
    }

    @Override
    public eag<?> a() {
        return eag.i;
    }

    @Override
    public /* synthetic */ boolean test(Object object, Object object2) {
        return this.a((dds)object, (jd)object2);
    }
}

