/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;

public final class vi
extends Record {
    private final int a;
    private final Map<String, va<?>> b;
    private final Map<String, vi> c;

    private vi(int $$0) {
        this($$0, new HashMap(), new HashMap<String, vi>());
    }

    public vi(int $$0, Map<String, va<?>> $$1, Map<String, vi> $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
    }

    public static vi a() {
        return new vi(1);
    }

    public void a(vh $$02) {
        if (this.a <= $$02.a().size()) {
            this.c.computeIfAbsent($$02.a().get(this.a - 1), $$0 -> new vi(this.a + 1)).a($$02);
        } else {
            this.b.put($$02.c(), $$02.b());
        }
    }

    public boolean a(va<?> $$0, String $$1) {
        return $$0.equals(this.c().get($$1));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vi.class, "depth;selectedFields;fieldsToRecurse", "a", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vi.class, "depth;selectedFields;fieldsToRecurse", "a", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vi.class, "depth;selectedFields;fieldsToRecurse", "a", "b", "c"}, this, $$0);
    }

    public int b() {
        return this.a;
    }

    public Map<String, va<?>> c() {
        return this.b;
    }

    public Map<String, vi> d() {
        return this.c;
    }
}

