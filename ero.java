/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public interface ero<T> {
    public kp<T> a();

    public T b();

    public T a(T var1, Stream<cuq> var2);

    public Stream<cuq> a(T var1);

    default public void a(cuq $$0, T $$1, Stream<cuq> $$2) {
        T $$3 = $$0.a(this.a(), $$1);
        T $$4 = this.a($$3, $$2);
        $$0.b(this.a(), $$4);
    }

    default public void a(cuq $$0, Stream<cuq> $$1) {
        this.a($$0, this.b(), $$1);
    }

    default public void a(cuq $$0, UnaryOperator<cuq> $$12) {
        T $$2 = $$0.a(this.a());
        if ($$2 != null) {
            UnaryOperator $$3 = $$1 -> {
                if ($$1.e()) {
                    return $$1;
                }
                cuq $$2 = (cuq)$$12.apply((cuq)$$1);
                $$2.f($$2.j());
                return $$2;
            };
            this.a($$0, this.a($$2).map($$3));
        }
    }
}

