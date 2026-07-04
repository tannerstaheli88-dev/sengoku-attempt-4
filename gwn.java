/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.net.InetSocketAddress;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class gwn {
    static final Logger a = LogUtils.getLogger();
    final fod b;
    volatile boolean c;
    @Nullable
    vt d;

    public gwn(fod $$0) {
        this.b = $$0;
    }

    public void a(final fcp $$0, gax $$1) {
        final fgo $$2 = fgo.Q();
        $$2.aR();
        $$2.aV().c(wz.c("mco.connect.success"));
        final String $$3 = $$1.a();
        final int $$4 = $$1.b();
        new Thread("Realms-connect-task"){

            @Override
            public void run() {
                InetSocketAddress $$02 = null;
                try {
                    $$02 = new InetSocketAddress($$3, $$4);
                    if (gwn.this.c) {
                        return;
                    }
                    gwn.this.d = vt.a($$02, $$2.m.aA(), $$2.aN().n());
                    if (gwn.this.c) {
                        return;
                    }
                    fze $$1 = new fze(gwn.this.d, $$2, $$0.e($$3), gwn.this.b, false, null, $$0 -> {}, null);
                    if ($$0.i()) {
                        $$1.a($$0.o);
                    }
                    if (gwn.this.c) {
                        return;
                    }
                    gwn.this.d.a($$3, $$4, $$1);
                    if (gwn.this.c) {
                        return;
                    }
                    gwn.this.d.a(new aiy($$2.X().c(), $$2.X().b()));
                    $$2.a(gal.a($$0));
                    $$2.aZ().a(gej.c.c, String.valueOf($$0.a), $$0.c);
                    $$2.ae().a(gwn.this.d, gtg.c.b);
                }
                catch (Exception $$22) {
                    $$2.ae().i();
                    if (gwn.this.c) {
                        return;
                    }
                    a.error("Couldn't connect to world", (Throwable)$$22);
                    String $$32 = $$22.toString();
                    if ($$02 != null) {
                        String $$42 = String.valueOf($$02) + ":" + $$4;
                        $$32 = $$32.replaceAll($$42, "");
                    }
                    gwm $$5 = new gwm(gwn.this.b, wy.r, wz.a("disconnect.genericReason", new Object[]{$$32}));
                    $$2.execute(() -> $$2.a($$5));
                }
            }
        }.start();
    }

    public void a() {
        this.c = true;
        if (this.d != null && this.d.i()) {
            this.d.a(wz.c("disconnect.genericReason"));
            this.d.n();
        }
    }

    public void b() {
        if (this.d != null) {
            if (this.d.i()) {
                this.d.b();
            } else {
                this.d.n();
            }
        }
    }
}

