/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import java.util.function.Consumer;

@FunctionalInterface
interface erz {
    public static final erz b = ($$0, $$1) -> false;
    public static final erz c = ($$0, $$1) -> true;

    public boolean expand(err var1, Consumer<esg> var2);

    default public erz and(erz $$0) {
        Objects.requireNonNull($$0);
        return ($$1, $$2) -> this.expand($$1, $$2) && $$0.expand($$1, $$2);
    }

    default public erz or(erz $$0) {
        Objects.requireNonNull($$0);
        return ($$1, $$2) -> this.expand($$1, $$2) || $$0.expand($$1, $$2);
    }
}

