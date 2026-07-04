/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class dxw<T extends dyb> {
    private final T a;
    @Nullable
    private kf b;

    public dxw(T $$0) {
        this.a = $$0;
    }

    public void a(aqu $$0) {
        this.c($$0);
    }

    public T a() {
        return this.a;
    }

    public void b(aqu $$02) {
        dxw.a($$02, this.b, $$0 -> $$0.b((dyb)this.a));
    }

    public void c(aqu $$0) {
        this.a.a().a($$0).map(kf::a).ifPresent($$1 -> {
            if (this.b == null || !this.b.equals($$1)) {
                dxw.a($$0, this.b, $$0 -> $$0.b((dyb)this.a));
                this.b = $$1;
                dxw.a($$0, this.b, $$0 -> $$0.a((dyb)this.a));
            }
        });
    }

    private static void a(dcz $$0, @Nullable kf $$1, Consumer<dyc> $$2) {
        if ($$1 == null) {
            return;
        }
        duy $$3 = $$0.a($$1.a(), $$1.c(), dvz.n, false);
        if ($$3 != null) {
            $$2.accept($$3.a($$1.b()));
        }
    }
}

