/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Consumer;

public interface fmb {
    public void m(int var1);

    public void n(int var1);

    public int D();

    public int E();

    public int y();

    public int w();

    default public fms H() {
        return new fms(this.D(), this.E(), this.y(), this.w());
    }

    default public void c(int $$0, int $$1) {
        this.m($$0);
        this.n($$1);
    }

    public void a(Consumer<fik> var1);
}

