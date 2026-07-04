/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class cbz
extends cbj {
    public static final float i = 0.001f;
    protected final float j;

    public cbz(btw $$0, double $$1) {
        this($$0, $$1, 0.001f);
    }

    public cbz(btw $$0, double $$1, float $$2) {
        super($$0, $$1);
        this.j = $$2;
    }

    @Override
    @Nullable
    protected exc h() {
        if (this.b.bi()) {
            exc $$0 = cem.a(this.b, 15, 7);
            return $$0 == null ? super.h() : $$0;
        }
        if (this.b.dR().i() >= this.j) {
            return cem.a(this.b, 10, 7);
        }
        return super.h();
    }
}

