/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.CommandDispatcher;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import javax.annotation.Nullable;

public record ik<T>(akr a, List<hw<T>> b) implements ig<T>,
ii<T>
{
    @Override
    public ii<T> a(@Nullable ub $$0, CommandDispatcher<T> $$1) throws ew {
        return this;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ik.class, "id;entries", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ik.class, "id;entries", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ik.class, "id;entries", "a", "b"}, this, $$0);
    }
}

