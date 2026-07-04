/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Function;

public abstract class fuf<E extends bsr>
extends fvk<E> {
    private final boolean a;
    private final float b;
    private final float f;
    private final float g;
    private final float h;
    private final float i;

    protected fuf(boolean $$0, float $$1, float $$2) {
        this($$0, $$1, $$2, 2.0f, 2.0f, 24.0f);
    }

    protected fuf(boolean $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this(gfh::e, $$0, $$1, $$2, $$3, $$4, $$5);
    }

    protected fuf(Function<akr, gfh> $$0, boolean $$1, float $$2, float $$3, float $$4, float $$5, float $$6) {
        super($$0);
        this.a = $$1;
        this.b = $$2;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
        this.i = $$6;
    }

    protected fuf() {
        this(false, 5.0f, 2.0f);
    }

    @Override
    public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
        if (this.e) {
            $$0.a();
            if (this.a) {
                float $$52 = 1.5f / this.g;
                $$0.b($$52, $$52, $$52);
            }
            $$0.a(0.0f, this.b / 16.0f, this.f / 16.0f);
            this.a().forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
            $$0.b();
            $$0.a();
            float $$6 = 1.0f / this.h;
            $$0.b($$6, $$6, $$6);
            $$0.a(0.0f, this.i / 16.0f, 0.0f);
            this.b().forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
            $$0.b();
        } else {
            this.a().forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
            this.b().forEach($$5 -> $$5.a($$0, $$1, $$2, $$3, $$4));
        }
    }

    protected abstract Iterable<fyk> a();

    protected abstract Iterable<fyk> b();
}

