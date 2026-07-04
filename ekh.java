/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.server.MinecraftServer;

public record ekh(aue a, ka b, enu c) {
    public static ekh a(aqu $$0) {
        MinecraftServer $$1 = $$0.o();
        return new ekh($$1.bg(), $$1.bc(), $$1.ba());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ekh.class, "resourceManager;registryAccess;structureTemplateManager", "a", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ekh.class, "resourceManager;registryAccess;structureTemplateManager", "a", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ekh.class, "resourceManager;registryAccess;structureTemplateManager", "a", "b", "c"}, this, $$0);
    }
}

