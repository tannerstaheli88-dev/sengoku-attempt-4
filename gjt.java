/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;

public class gjt<T extends chh>
extends gjd<T, fuy<T>> {
    private static final Map<bsx<?>, akr> a = Maps.newHashMap((Map)ImmutableMap.of(bsx.z, (Object)akr.b("textures/entity/horse/donkey.png"), bsx.at, (Object)akr.b("textures/entity/horse/mule.png")));

    public gjt(gkj.a $$0, float $$1, fyi $$2) {
        super($$0, new fuy($$0.a($$2)), $$1);
    }

    @Override
    public akr a(T $$0) {
        return a.get(((bsr)$$0).am());
    }
}

