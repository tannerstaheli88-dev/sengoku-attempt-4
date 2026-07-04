/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.function.Predicate;

@FunctionalInterface
public interface ekf<C extends eei> {
    public Optional<eke<C>> createGenerator(a<C> var1);

    public static <C extends eei> ekf<C> simple(Predicate<a<C>> $$0, eke<C> $$1) {
        Optional $$22 = Optional.of($$1);
        return $$2 -> $$0.test($$2) ? $$22 : Optional.empty();
    }

    public static <C extends eei> Predicate<a<C>> checkForBiomeOnTop(dyy.a $$0) {
        return $$1 -> $$1.a($$0);
    }

    public record a<C extends eei>(duz a, dea b, dzm c, long d, dcd e, C f, dcy g, Predicate<jm<ddw>> h, enu i, ka j) {
        public boolean a(dyy.a $$0) {
            int $$1 = this.e.b();
            int $$2 = this.e.c();
            int $$3 = this.a.c($$1, $$2, $$0, this.g, this.c);
            jm<ddw> $$4 = this.a.d().getNoiseBiome(jx.a($$1), jx.a($$3), jx.a($$2), this.c.b());
            return this.h.test($$4);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "chunkGenerator;biomeSource;randomState;seed;chunkPos;config;heightAccessor;validBiome;structureTemplateManager;registryAccess", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "chunkGenerator;biomeSource;randomState;seed;chunkPos;config;heightAccessor;validBiome;structureTemplateManager;registryAccess", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "chunkGenerator;biomeSource;randomState;seed;chunkPos;config;heightAccessor;validBiome;structureTemplateManager;registryAccess", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this, $$0);
        }
    }
}

