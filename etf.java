/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.BiFunction;
import java.util.function.Consumer;

public interface etf
extends ers,
BiFunction<cuq, err, cuq> {
    public etg<? extends etf> b();

    public static Consumer<cuq> a(BiFunction<cuq, err, cuq> $$0, Consumer<cuq> $$1, err $$2) {
        return $$3 -> $$1.accept((cuq)$$0.apply((cuq)$$3, $$2));
    }

    public static interface a {
        public etf b();
    }
}

