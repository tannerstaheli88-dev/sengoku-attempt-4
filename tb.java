/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

public class tb {
    final sx a;
    private final List<su> b = Lists.newArrayList();
    private long c;

    tb(sx $$0) {
        this.a = $$0;
        this.c = $$0.o();
    }

    public tb a(Runnable $$0) {
        this.b.add(su.a($$0));
        return this;
    }

    public tb a(long $$0, Runnable $$1) {
        this.b.add(su.a($$0, $$1));
        return this;
    }

    public tb a(int $$0) {
        return this.a($$0, () -> {});
    }

    public tb b(Runnable $$0) {
        this.b.add(su.a(() -> this.c($$0)));
        return this;
    }

    public tb a(int $$0, Runnable $$1) {
        this.b.add(su.a(() -> {
            if (this.a.o() < this.c + (long)$$0) {
                throw new sp("Test timed out before sequence completed");
            }
            this.c($$1);
        }));
        return this;
    }

    public tb b(int $$0, Runnable $$1) {
        this.b.add(su.a(() -> {
            if (this.a.o() < this.c + (long)$$0) {
                this.c($$1);
                throw new sp("Test timed out before sequence completed");
            }
        }));
        return this;
    }

    public void a() {
        this.b.add(su.a(this.a::l));
    }

    public void a(Supplier<Exception> $$0) {
        this.b.add(su.a(() -> this.a.a((Throwable)$$0.get())));
    }

    public a b() {
        a $$0 = new a();
        this.b.add(su.a(() -> $$0.a(this.a.o())));
        return $$0;
    }

    public void a(long $$0) {
        try {
            this.c($$0);
        }
        catch (sp sp2) {
            // empty catch block
        }
    }

    public void b(long $$0) {
        try {
            this.c($$0);
        }
        catch (sp $$1) {
            this.a.a($$1);
        }
    }

    private void c(Runnable $$0) {
        try {
            $$0.run();
        }
        catch (sp $$1) {
            this.a.a($$1);
        }
    }

    private void c(long $$0) {
        Iterator<su> $$1 = this.b.iterator();
        while ($$1.hasNext()) {
            su $$2 = $$1.next();
            $$2.b.run();
            $$1.remove();
            long $$3 = $$0 - this.c;
            long $$4 = this.c;
            this.c = $$0;
            if ($$2.a == null || $$2.a == $$3) continue;
            this.a.a(new sp("Succeeded in invalid tick: expected " + ($$4 + $$2.a) + ", but current tick is " + $$0));
            break;
        }
    }

    public class a {
        private static final long b = -1L;
        private long c = -1L;

        void a(long $$0) {
            if (this.c != -1L) {
                throw new IllegalStateException("Condition already triggered at " + this.c);
            }
            this.c = $$0;
        }

        public void a() {
            long $$0 = tb.this.a.o();
            if (this.c != $$0) {
                if (this.c == -1L) {
                    throw new sp("Condition not triggered (t=" + $$0 + ")");
                }
                throw new sp("Condition triggered at " + this.c + ", (t=" + $$0 + ")");
            }
        }
    }
}

