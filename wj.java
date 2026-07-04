/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public class wj
extends vt {
    private static final Logger h = LogUtils.getLogger();
    private static final wz i = wz.c("disconnect.exceeded_packet_rate");
    private final int j;

    public wj(int $$0) {
        super(zh.a);
        this.j = $$0;
    }

    @Override
    protected void c() {
        super.c();
        float $$0 = this.o();
        if ($$0 > (float)this.j) {
            h.warn("Player exceeded rate-limit (sent {} packets per second)", (Object)Float.valueOf($$0));
            this.a(new zp(i), wg.a(() -> this.a(i)));
            this.m();
        }
    }
}

