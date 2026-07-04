/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Consumer;

@FunctionalInterface
public interface gvn {
    public static final gvn a = ($$0, $$1) -> {};

    default public gvn decorate(Consumer<gvr.a> $$0) {
        return ($$1, $$22) -> this.send($$1, $$2 -> {
            $$22.accept($$2);
            $$0.accept((gvr.a)$$2);
        });
    }

    public void send(gvo var1, Consumer<gvr.a> var2);
}

