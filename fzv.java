/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  com.mojang.logging.LogUtils
 *  io.netty.bootstrap.Bootstrap
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelException
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelInitializer
 *  io.netty.channel.ChannelOption
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.socket.nio.NioSocketChannel
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;

public class fzv {
    private static final Logger a = LogUtils.getLogger();
    private static final wz b = wz.c("multiplayer.status.cannot_connect").b(-65536);
    private final List<vt> c = Collections.synchronizedList(Lists.newArrayList());

    public void a(final fzt $$0, final Runnable $$1, final Runnable $$2) throws UnknownHostException {
        final gax $$3 = gax.a($$0.b);
        Optional<InetSocketAddress> $$4 = gaz.a.a($$3).map(gaw::d);
        if ($$4.isEmpty()) {
            this.a(fnc.b, $$0);
            return;
        }
        final InetSocketAddress $$5 = $$4.get();
        final vt $$6 = vt.a($$5, false, null);
        this.c.add($$6);
        $$0.d = wz.c("multiplayer.status.pinging");
        $$0.i = Collections.emptyList();
        ajo $$7 = new ajo(){
            private boolean h;
            private boolean i;
            private long j;

            @Override
            public void a(ajp $$02) {
                if (this.i) {
                    $$6.a(wz.c("multiplayer.status.unrequested"));
                    return;
                }
                this.i = true;
                ajq $$12 = $$02.b();
                $$0.d = $$12.a();
                $$12.c().ifPresentOrElse($$1 -> {
                    $$02.h = wz.b($$1.b());
                    $$02.g = $$1.c();
                }, () -> {
                    $$02.h = wz.c("multiplayer.status.old");
                    $$02.g = 0;
                });
                $$12.b().ifPresentOrElse($$1 -> {
                    $$02.c = fzv.a($$1.b(), $$1.a());
                    $$02.e = $$1;
                    if (!$$1.c().isEmpty()) {
                        ArrayList<wz> $$22 = new ArrayList<wz>($$1.c().size());
                        for (GameProfile $$32 : $$1.c()) {
                            $$22.add(wz.b($$32.getName()));
                        }
                        if ($$1.c().size() < $$1.b()) {
                            $$22.add(wz.a("multiplayer.status.and_more", $$1.b() - $$1.c().size()));
                        }
                        $$02.i = $$22;
                    } else {
                        $$02.i = List.of();
                    }
                }, () -> {
                    $$02.c = wz.c("multiplayer.status.unknown").a(n.i);
                });
                $$12.d().ifPresent($$2 -> {
                    if (!Arrays.equals($$2.a(), $$0.c())) {
                        $$0.a(fzt.b($$2.a()));
                        $$1.run();
                    }
                });
                this.j = ad.c();
                $$6.a(new ajm(this.j));
                this.h = true;
            }

            @Override
            public void a(ajj $$02) {
                long $$12 = this.j;
                long $$22 = ad.c();
                $$0.f = $$22 - $$12;
                $$6.a(wz.c("multiplayer.status.finished"));
                $$2.run();
            }

            @Override
            public void a(vv $$02) {
                if (!this.h) {
                    fzv.this.a($$02.a(), $$0);
                    fzv.this.a($$5, $$3, $$0);
                }
            }

            @Override
            public boolean c() {
                return $$6.i();
            }
        };
        try {
            $$6.a($$3.a(), $$3.b(), $$7);
            $$6.a(ajs.a);
        }
        catch (Throwable $$8) {
            a.error("Failed to ping server {}", (Object)$$3, (Object)$$8);
        }
    }

    void a(wz $$0, fzt $$1) {
        a.error("Can't ping {}: {}", (Object)$$1.b, (Object)$$0.getString());
        $$1.d = b;
        $$1.c = wy.a;
    }

    void a(InetSocketAddress $$0, final gax $$1, final fzt $$2) {
        ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)vt.e.get())).handler((ChannelHandler)new ChannelInitializer<Channel>(this){

            protected void initChannel(Channel $$0) {
                try {
                    $$0.config().setOption(ChannelOption.TCP_NODELAY, (Object)true);
                }
                catch (ChannelException channelException) {
                    // empty catch block
                }
                $$0.pipeline().addLast(new ChannelHandler[]{new fzm($$1, ($$1, $$2, $$3, $$4, $$5) -> {
                    $$2.a(fzt.b.d);
                    $$0.h = wz.b($$2);
                    $$0.d = wz.b($$3);
                    $$0.c = fzv.a($$4, $$5);
                    $$0.e = new ajq.b($$5, $$4, List.of());
                })});
            }
        })).channel(NioSocketChannel.class)).connect($$0.getAddress(), $$0.getPort());
    }

    public static wz a(int $$0, int $$1) {
        xn $$2 = wz.b(Integer.toString($$0)).a(n.h);
        xn $$3 = wz.b(Integer.toString($$1)).a(n.h);
        return wz.a("multiplayer.status.player_count", $$2, $$3).a(n.i);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a() {
        List<vt> list = this.c;
        synchronized (list) {
            Iterator<vt> $$0 = this.c.iterator();
            while ($$0.hasNext()) {
                vt $$1 = $$0.next();
                if ($$1.i()) {
                    $$1.b();
                    continue;
                }
                $$0.remove();
                $$1.n();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b() {
        List<vt> list = this.c;
        synchronized (list) {
            Iterator<vt> $$0 = this.c.iterator();
            while ($$0.hasNext()) {
                vt $$1 = $$0.next();
                if (!$$1.i()) continue;
                $$0.remove();
                $$1.a(wz.c("multiplayer.status.cancelled"));
            }
        }
    }
}

