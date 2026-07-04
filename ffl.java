/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public class ffl
extends ffn {
    private static final Logger b = LogUtils.getLogger();
    private static final wz c = wz.c("mco.download.preparing");
    private final long d;
    private final int e;
    private final fod f;
    private final String g;

    public ffl(long $$0, int $$1, String $$2, fod $$3) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$3;
        this.g = $$2;
    }

    @Override
    public void run() {
        fby $$02 = fby.a();
        for (int $$1 = 0; $$1 < 25; ++$$1) {
            try {
                if (this.d()) {
                    return;
                }
                fdd $$2 = $$02.b(this.d, this.e);
                ffl.a(1L);
                if (this.d()) {
                    return;
                }
                ffl.a(new fea(this.f, $$2, this.g, $$0 -> {}));
                return;
            }
            catch (fdk $$3) {
                if (this.d()) {
                    return;
                }
                ffl.a($$3.c);
                continue;
            }
            catch (fdj $$4) {
                if (this.d()) {
                    return;
                }
                b.error("Couldn't download world data", (Throwable)$$4);
                ffl.a(new feb($$4, this.f));
                return;
            }
            catch (Exception $$5) {
                if (this.d()) {
                    return;
                }
                b.error("Couldn't download world data", (Throwable)$$5);
                this.a($$5);
                return;
            }
        }
    }

    @Override
    public wz a() {
        return c;
    }
}

