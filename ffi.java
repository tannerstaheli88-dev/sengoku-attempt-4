/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public class ffi
extends ffn {
    private static final Logger b = LogUtils.getLogger();
    private static final wz c = wz.c("mco.configure.world.closing");
    private final fcp d;
    private final fdx e;

    public ffi(fcp $$0, fdx $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    @Override
    public void run() {
        fby $$0 = fby.a();
        for (int $$1 = 0; $$1 < 25; ++$$1) {
            if (this.d()) {
                return;
            }
            try {
                boolean $$2 = $$0.g(this.d.a);
                if (!$$2) continue;
                this.e.f();
                this.d.e = fcp.c.a;
                ffi.a(this.e);
                break;
            }
            catch (fdk $$3) {
                if (this.d()) {
                    return;
                }
                ffi.a($$3.c);
                continue;
            }
            catch (Exception $$4) {
                if (this.d()) {
                    return;
                }
                b.error("Failed to close server", (Throwable)$$4);
                this.a($$4);
            }
        }
    }

    @Override
    public wz a() {
        return c;
    }
}

