/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

public class fzx {
    private final Map<akq<? extends jz<?>>, awx.a> a = new HashMap();

    public void a(akq<? extends jz<?>> $$0, awx.a $$1) {
        this.a.put($$0, $$1);
    }

    private static void a() {
        dpv.f();
        dga.a();
    }

    private void a(ka $$0, Predicate<akq<? extends jz<?>>> $$1) {
        this.a.forEach(($$2, $$3) -> {
            if ($$1.test((akq<? extends jz<?>>)$$2)) {
                $$3.a($$0.d($$2));
            }
        });
    }

    public void a(ka $$02, boolean $$1) {
        if ($$1) {
            this.a($$02, kd.a::contains);
        } else {
            $$02.c().filter($$0 -> !kd.a.contains($$0.a())).forEach($$0 -> $$0.b().n());
            this.a($$02, (akq<? extends jz<?>> $$0) -> true);
            fzx.a();
        }
    }
}

