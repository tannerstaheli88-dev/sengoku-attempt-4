/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.function.Consumer;

public final class sr
extends Record {
    private final String b;
    private final Collection<sx> c;
    private final Consumer<aqu> d;
    private final Consumer<aqu> e;
    public static final String a = "defaultBatch";

    public sr(String $$0, Collection<sx> $$1, Consumer<aqu> $$2, Consumer<aqu> $$3) {
        if ($$1.isEmpty()) {
            throw new IllegalArgumentException("A GameTestBatch must include at least one GameTestInfo!");
        }
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sr.class, "name;gameTestInfos;beforeBatchFunction;afterBatchFunction", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sr.class, "name;gameTestInfos;beforeBatchFunction;afterBatchFunction", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sr.class, "name;gameTestInfos;beforeBatchFunction;afterBatchFunction", "b", "c", "d", "e"}, this, $$0);
    }

    public String a() {
        return this.b;
    }

    public Collection<sx> b() {
        return this.c;
    }

    public Consumer<aqu> c() {
        return this.d;
    }

    public Consumer<aqu> d() {
        return this.e;
    }
}

