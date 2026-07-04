/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.time.Duration;
import javax.annotation.Nullable;

public class fka {
    @Nullable
    private fjx a;
    private Duration b = Duration.ZERO;
    private long c;
    private boolean d;

    public void a(Duration $$0) {
        this.b = $$0;
    }

    public void a(@Nullable fjx $$0) {
        this.a = $$0;
    }

    @Nullable
    public fjx a() {
        return this.a;
    }

    public void a(boolean $$0, boolean $$1, fms $$2) {
        fod $$4;
        boolean $$3;
        if (this.a == null) {
            this.d = false;
            return;
        }
        boolean bl2 = $$3 = $$0 || $$1 && fgo.Q().aU().b();
        if ($$3 != this.d) {
            if ($$3) {
                this.c = ad.c();
            }
            this.d = $$3;
        }
        if ($$3 && ad.c() - this.c > this.b.toMillis() && ($$4 = fgo.Q().y) != null) {
            $$4.a(this.a, this.a($$2, $$0, $$1), $$1);
        }
    }

    private fqo a(fms $$0, boolean $$1, boolean $$2) {
        if (!$$1 && $$2 && fgo.Q().aU().b()) {
            return new fqj($$0);
        }
        return new fqq($$0);
    }

    public void a(fmi $$0) {
        if (this.a != null) {
            this.a.b($$0);
        }
    }
}

