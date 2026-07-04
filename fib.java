/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class fib {
    public static final float a = 200.0f;
    private final List<a> b = new ArrayList<a>();

    public fib a(a $$0) {
        this.b.add($$0);
        return this;
    }

    public fib a(fib $$0, BooleanSupplier $$1) {
        return this.a(($$2, $$3) -> {
            if ($$1.getAsBoolean()) {
                $$0.b($$2, $$3);
            }
        });
    }

    public void a(fhz $$0, fgf $$1) {
        $$0.c().a();
        this.b($$0, $$1);
        $$0.c().b();
    }

    private void b(fhz $$0, fgf $$1) {
        for (a $$2 : this.b) {
            $$2.render($$0, $$1);
            $$0.c().a(0.0f, 0.0f, 200.0f);
        }
    }

    public static interface a {
        public void render(fhz var1, fgf var2);
    }
}

