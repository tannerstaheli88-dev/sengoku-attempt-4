/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import java.util.List;
import javax.annotation.Nullable;

public class gwi {
    private final fgo a;
    @Nullable
    private gwj b;
    private final List<a> c = Lists.newArrayList();
    private final gwb d;

    public gwi(fgo $$0, fgs $$1) {
        this.a = $$0;
        this.d = new gwb(this, $$1);
    }

    public void a(gdz $$0) {
        if (this.b != null) {
            this.b.a($$0);
        }
    }

    public void a(double $$0, double $$1) {
        if (this.b != null) {
            this.b.a($$0, $$1);
        }
    }

    public void a(@Nullable fzf $$0, @Nullable exa $$1) {
        if (this.b != null && $$1 != null && $$0 != null) {
            this.b.a($$0, $$1);
        }
    }

    public void a(fzf $$0, jd $$1, dtc $$2, float $$3) {
        if (this.b != null) {
            this.b.a($$0, $$1, $$2, $$3);
        }
    }

    public void a() {
        if (this.b != null) {
            this.b.c();
        }
    }

    public void a(cuq $$0) {
        if (this.b != null) {
            this.b.a($$0);
        }
    }

    public void b() {
        if (this.b == null) {
            return;
        }
        this.b.b();
        this.b = null;
    }

    public void c() {
        if (this.b != null) {
            this.b();
        }
        this.b = this.a.m.r.a(this);
    }

    public void a(fkx $$0, int $$1) {
        this.c.add(new a($$0, $$1));
        this.a.aw().a($$0);
    }

    public void a(fkx $$0) {
        this.c.removeIf($$1 -> $$1.a == $$0);
        $$0.c();
    }

    public void d() {
        this.c.removeIf(a::a);
        if (this.b != null) {
            if (this.a.r != null) {
                this.b.a();
            } else {
                this.b();
            }
        } else if (this.a.r != null) {
            this.c();
        }
    }

    public void a(gwk $$0) {
        this.a.m.r = $$0;
        this.a.m.aw();
        if (this.b != null) {
            this.b.b();
            this.b = $$0.a(this);
        }
    }

    public fgo e() {
        return this.a;
    }

    public boolean f() {
        if (this.a.q == null) {
            return false;
        }
        return this.a.q.j() == dct.a;
    }

    public static wz a(String $$0) {
        return wz.d("key." + $$0).a(n.r);
    }

    public void a(cuq $$0, cuq $$1, cqd $$2) {
        this.d.a($$0, $$1, $$2);
    }

    static final class a {
        final fkx a;
        private final int b;
        private int c;

        a(fkx $$0, int $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        private boolean a() {
            this.a.a(Math.min((float)(++this.c) / (float)this.b, 1.0f));
            if (this.c > this.b) {
                this.a.c();
                return true;
            }
            return false;
        }
    }
}

