/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class fmk<T> {
    private final T b;
    private final BiConsumer<Consumer<String>, T> c;
    public static final fmk<?> a = new fmk<azs>(azs.a, ($$0, $$1) -> {});

    private fmk(T $$0, BiConsumer<Consumer<String>, T> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public static fmk<?> a(String $$0) {
        return new fmk<String>($$0, Consumer::accept);
    }

    public static fmk<?> a(wz $$02) {
        return new fmk<wz>($$02, ($$0, $$1) -> $$0.accept($$1.getString()));
    }

    public static fmk<?> a(List<wz> $$0) {
        return new fmk<List>($$0, ($$1, $$2) -> $$0.stream().map(wz::getString).forEach((Consumer<String>)$$1));
    }

    public void a(Consumer<String> $$0) {
        this.c.accept($$0, (Consumer<String>)this.b);
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof fmk) {
            fmk $$1 = (fmk)$$0;
            return $$1.c == this.c && $$1.b.equals(this.b);
        }
        return false;
    }

    public int hashCode() {
        int $$0 = this.b.hashCode();
        $$0 = 31 * $$0 + this.c.hashCode();
        return $$0;
    }
}

