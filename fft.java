/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public class fft
extends ffn {
    private static final Logger b = LogUtils.getLogger();
    private static final wz c = wz.c("mco.backup.restoring");
    private final fce d;
    private final long e;
    private final fdx f;

    public fft(fce $$0, long $$1, fdx $$2) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    @Override
    public void run() {
        fby $$0 = fby.a();
        for (int $$1 = 0; $$1 < 25; ++$$1) {
            try {
                if (this.d()) {
                    return;
                }
                $$0.b(this.e, this.d.a);
                fft.a(1L);
                if (this.d()) {
                    return;
                }
                fft.a(this.f.g());
                return;
            }
            catch (fdk $$2) {
                if (this.d()) {
                    return;
                }
                fft.a($$2.c);
                continue;
            }
            catch (fdj $$3) {
                if (this.d()) {
                    return;
                }
                b.error("Couldn't restore backup", (Throwable)$$3);
                fft.a(new feb($$3, (fod)this.f));
                return;
            }
            catch (Exception $$4) {
                if (this.d()) {
                    return;
                }
                b.error("Couldn't restore backup", (Throwable)$$4);
                this.a($$4);
                return;
            }
        }
    }

    @Override
    public wz a() {
        return c;
    }
}

