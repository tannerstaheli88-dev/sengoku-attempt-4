/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public class ffv
extends ffn {
    private static final Logger b = LogUtils.getLogger();
    private static final wz c = wz.c("mco.minigame.world.slot.screen.title");
    private final long d;
    private final int e;
    private final Runnable f;

    public ffv(long $$0, int $$1, Runnable $$2) {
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
                if (!$$0.a(this.d, this.e)) continue;
                this.f.run();
                break;
            }
            catch (fdk $$2) {
                if (this.d()) {
                    return;
                }
                ffv.a($$2.c);
                continue;
            }
            catch (Exception $$3) {
                if (this.d()) {
                    return;
                }
                b.error("Couldn't switch world!");
                this.a($$3);
            }
        }
    }

    @Override
    public wz a() {
        return c;
    }
}

