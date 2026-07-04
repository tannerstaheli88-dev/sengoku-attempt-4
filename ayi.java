/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 */
import com.google.common.base.Suppliers;
import java.util.function.Supplier;

@Deprecated
public class ayi<T> {
    private final Supplier<T> a = Suppliers.memoize($$0::get);

    public ayi(Supplier<T> $$0) {
    }

    public T a() {
        return this.a.get();
    }
}

