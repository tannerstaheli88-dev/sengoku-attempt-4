/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

public abstract class cdy<E extends btn> {
    private static final ayw a = ayw.b();
    private static final int c = 20;
    protected static final int b = 16;
    private static final cef d = cef.b().a(16.0);
    private static final cef e = cef.b().a(16.0).e();
    private static final cef f = cef.a().a(16.0);
    private static final cef g = cef.a().a(16.0).e();
    private static final cef h = cef.a().a(16.0).d();
    private static final cef i = cef.a().a(16.0).d().e();
    private final int j;
    private long k;

    public cdy(int $$0) {
        this.j = $$0;
        this.k = a.a($$0);
    }

    public cdy() {
        this(20);
    }

    public final void b(aqu $$0, E $$1) {
        if (--this.k <= 0L) {
            this.k = this.j;
            this.a($$0, $$1);
        }
    }

    protected abstract void a(aqu var1, E var2);

    public abstract Set<ccs<?>> a();

    public static boolean b(btn $$0, btn $$1) {
        if ($$0.dT().b(ccs.o, $$1)) {
            return e.a($$0, $$1);
        }
        return d.a($$0, $$1);
    }

    public static boolean c(btn $$0, btn $$1) {
        if ($$0.dT().b(ccs.o, $$1)) {
            return g.a($$0, $$1);
        }
        return f.a($$0, $$1);
    }

    public static boolean d(btn $$0, btn $$1) {
        if ($$0.dT().b(ccs.o, $$1)) {
            return i.a($$0, $$1);
        }
        return h.a($$0, $$1);
    }
}

