/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Consumer;

public interface fma
extends fmb {
    public void b(Consumer<fmb> var1);

    @Override
    default public void a(Consumer<fik> $$0) {
        this.b($$1 -> $$1.a($$0));
    }

    default public void a() {
        this.b($$0 -> {
            if ($$0 instanceof fma) {
                fma $$1 = (fma)$$0;
                $$1.a();
            }
        });
    }
}

