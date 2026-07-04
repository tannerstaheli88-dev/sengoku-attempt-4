/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class gqv {
    private final akr a;
    private final auc b;
    private final AtomicReference<faj> c = new AtomicReference();
    private final AtomicInteger d;

    public gqv(akr $$0, auc $$1, int $$2) {
        this.a = $$0;
        this.b = $$1;
        this.d = new AtomicInteger($$2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public faj a() throws IOException {
        faj $$0 = this.c.get();
        if ($$0 == null) {
            gqv gqv2 = this;
            synchronized (gqv2) {
                $$0 = this.c.get();
                if ($$0 == null) {
                    try (InputStream $$1 = this.b.d();){
                        $$0 = faj.a($$1);
                        this.c.set($$0);
                    }
                    catch (IOException $$2) {
                        throw new IOException("Failed to load image " + String.valueOf(this.a), $$2);
                    }
                }
            }
        }
        return $$0;
    }

    public void b() {
        faj $$1;
        int $$0 = this.d.decrementAndGet();
        if ($$0 <= 0 && ($$1 = (faj)this.c.getAndSet(null)) != null) {
            $$1.close();
        }
    }
}

