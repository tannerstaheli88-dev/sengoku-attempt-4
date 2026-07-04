/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public record dab(cuq a, @Nullable bsy b, @Nullable btn c, Consumer<cul> d) {
    public dab(cuq $$0, bsy $$1, btn $$22) {
        this($$0, $$1, $$22, $$2 -> $$22.a((cul)$$2, $$1));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dab.class, "itemStack;inSlot;owner;onBreak", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dab.class, "itemStack;inSlot;owner;onBreak", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dab.class, "itemStack;inSlot;owner;onBreak", "a", "b", "c", "d"}, this, $$0);
    }
}

