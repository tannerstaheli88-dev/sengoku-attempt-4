/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class dtl
implements Predicate<dtc> {
    public static final Predicate<dtc> a = $$0 -> true;
    private final dtd<dfy, dtc> b;
    private final Map<duf<?>, Predicate<Object>> c = Maps.newHashMap();

    private dtl(dtd<dfy, dtc> $$0) {
        this.b = $$0;
    }

    public static dtl a(dfy $$0) {
        return new dtl($$0.l());
    }

    public boolean a(@Nullable dtc $$0) {
        if ($$0 == null || !$$0.b().equals(this.b.c())) {
            return false;
        }
        if (this.c.isEmpty()) {
            return true;
        }
        for (Map.Entry<duf<?>, Predicate<Object>> $$1 : this.c.entrySet()) {
            if (this.a($$0, $$1.getKey(), $$1.getValue())) continue;
            return false;
        }
        return true;
    }

    protected <T extends Comparable<T>> boolean a(dtc $$0, duf<T> $$1, Predicate<Object> $$2) {
        T $$3 = $$0.c($$1);
        return $$2.test($$3);
    }

    public <V extends Comparable<V>> dtl a(duf<V> $$0, Predicate<Object> $$1) {
        if (!this.b.d().contains($$0)) {
            throw new IllegalArgumentException(String.valueOf(this.b) + " cannot support property " + String.valueOf($$0));
        }
        this.c.put($$0, $$1);
        return this;
    }

    @Override
    public /* synthetic */ boolean test(@Nullable Object object) {
        return this.a((dtc)object);
    }
}

