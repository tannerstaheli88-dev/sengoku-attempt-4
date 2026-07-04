/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  io.netty.channel.ChannelFuture
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import io.netty.channel.ChannelFuture;
import java.net.InetSocketAddress;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fnc
extends fod {
    private static final AtomicInteger c = new AtomicInteger(0);
    static final Logger r = LogUtils.getLogger();
    private static final long s = 2000L;
    public static final wz a = wz.c("connect.aborted");
    public static final wz b = wz.a("disconnect.genericReason", wz.c("disconnect.unknownHost"));
    @Nullable
    volatile vt u;
    @Nullable
    ChannelFuture v;
    volatile boolean w;
    final fod x;
    private wz y = wz.c("connect.connecting");
    private long z = -1L;
    final wz A;

    private fnc(fod $$0, wz $$1) {
        super(fgg.a);
        this.x = $$0;
        this.A = $$1;
    }

    public static void a(fod $$0, fgo $$1, gax $$2, fzt $$3, boolean $$4, @Nullable fzy $$5) {
        wz $$8;
        if ($$1.y instanceof fnc) {
            r.error("Attempt to connect while already connecting");
            return;
        }
        if ($$5 != null) {
            wz $$6 = wy.q;
        } else if ($$4) {
            wz $$7 = gei.a;
        } else {
            $$8 = wy.r;
        }
        fnc $$9 = new fnc($$0, $$8);
        if ($$5 != null) {
            $$9.a(wz.c("connect.transferring"));
        }
        $$1.y();
        $$1.aR();
        $$1.a(gal.a($$3.b));
        $$1.aZ().a(gej.c.b, $$3.b, $$3.a);
        $$1.a($$9);
        $$9.a($$1, $$2, $$3, $$5);
    }

    private void a(final fgo $$0, final gax $$1, final fzt $$2, final @Nullable fzy $$3) {
        r.info("Connecting to {}, {}", (Object)$$1.a(), (Object)$$1.b());
        Thread $$4 = new Thread("Server Connector #" + c.incrementAndGet()){

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             * WARNING - void declaration
             */
            @Override
            public void run() {
                InetSocketAddress $$02 = null;
                try {
                    if (fnc.this.w) {
                        return;
                    }
                    Optional<InetSocketAddress> $$12 = gaz.a.a($$1).map(gaw::d);
                    if (fnc.this.w) {
                        return;
                    }
                    if ($$12.isEmpty()) {
                        $$0.execute(() -> $$0.a(new fnk(fnc.this.x, fnc.this.A, b)));
                        return;
                    }
                    $$02 = $$12.get();
                    fnc fnc2 = fnc.this;
                    synchronized (fnc2) {
                        if (fnc.this.w) {
                            return;
                        }
                        vt $$22 = new vt(zh.b);
                        $$22.a($$0.aN().n());
                        fnc.this.v = vt.a($$02, $$0.m.aA(), $$22);
                    }
                    fnc.this.v.syncUninterruptibly();
                    fnc2 = fnc.this;
                    synchronized (fnc2) {
                        void $$32;
                        if (fnc.this.w) {
                            $$32.a(a);
                            return;
                        }
                        fnc.this.u = $$32;
                        $$0.ae().a((vt)$$32, 1.a($$2.b()));
                    }
                    fnc.this.u.a($$02.getHostName(), $$02.getPort(), aiv.b, aiv.d, new fze(fnc.this.u, $$0, $$2, fnc.this.x, false, null, fnc.this::a, $$3), $$3 != null);
                    fnc.this.u.a(new aiy($$0.X().c(), $$0.X().b()));
                }
                catch (Exception $$4) {
                    Exception $$7;
                    if (fnc.this.w) {
                        return;
                    }
                    Throwable throwable = $$4.getCause();
                    if (throwable instanceof Exception) {
                        Exception $$5;
                        Exception $$6 = $$5 = (Exception)throwable;
                    } else {
                        $$7 = $$4;
                    }
                    r.error("Couldn't connect to server", (Throwable)$$4);
                    String $$8 = $$02 == null ? $$7.getMessage() : $$7.getMessage().replaceAll($$02.getHostName() + ":" + $$02.getPort(), "").replaceAll($$02.toString(), "");
                    $$0.execute(() -> $$0.a(new fnk(fnc.this.x, fnc.this.A, wz.a("disconnect.genericReason", new Object[]{$$8}))));
                }
            }

            private static gtg.c a(fzt.a $$02) {
                return switch ($$02) {
                    default -> throw new MatchException(null, null);
                    case fzt.a.a -> gtg.c.b;
                    case fzt.a.b -> gtg.c.c;
                    case fzt.a.c -> gtg.c.a;
                };
            }
        };
        $$4.setUncaughtExceptionHandler(new r(r));
        $$4.start();
    }

    private void a(wz $$0) {
        this.y = $$0;
    }

    @Override
    public void e() {
        if (this.u != null) {
            if (this.u.i()) {
                this.u.b();
            } else {
                this.u.n();
            }
        }
    }

    @Override
    public boolean aJ_() {
        return false;
    }

    @Override
    protected void aT_() {
        this.c(fim.a(wy.e, (fim $$0) -> {
            fnc fnc2 = this;
            synchronized (fnc2) {
                this.w = true;
                if (this.v != null) {
                    this.v.cancel(true);
                    this.v = null;
                }
                if (this.u != null) {
                    this.u.a(a);
                }
            }
            this.l.a(this.x);
        }).a(this.m / 2 - 100, this.n / 4 + 120 + 12, 200, 20).a());
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        long $$4 = ad.c();
        if ($$4 - this.z > 2000L) {
            this.z = $$4;
            this.l.aV().c(wz.c("narrator.joining"));
        }
        $$0.a(this.o, this.y, this.m / 2, this.n / 2 - 50, 0xFFFFFF);
    }
}

