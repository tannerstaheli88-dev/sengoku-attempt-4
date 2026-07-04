/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Ints
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 *  com.mojang.authlib.yggdrasil.ProfileResult
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.Validate
 *  org.slf4j.Logger
 */
import com.google.common.primitives.Ints;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.logging.LogUtils;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.security.PrivateKey;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.Validate;
import org.slf4j.Logger;

public class arw
implements aiw,
wn {
    private static final AtomicInteger b = new AtomicInteger(0);
    static final Logger c = LogUtils.getLogger();
    private static final int d = 600;
    private final byte[] e;
    final MinecraftServer f;
    final vt g;
    private volatile a h = a.a;
    private int i;
    @Nullable
    String j;
    @Nullable
    private GameProfile k;
    private final String l = "";
    private final boolean m;

    public arw(MinecraftServer $$0, vt $$1, boolean $$2) {
        this.f = $$0;
        this.g = $$1;
        this.e = Ints.toByteArray((int)ayw.a().f());
        this.m = $$2;
    }

    @Override
    public void d() {
        if (this.h == a.e) {
            this.c(Objects.requireNonNull(this.k));
        }
        if (this.h == a.f && !this.a(Objects.requireNonNull(this.k))) {
            this.d(this.k);
        }
        if (this.i++ == 600) {
            this.a(wz.c("multiplayer.disconnect.slow_login"));
        }
    }

    @Override
    public boolean c() {
        return this.g.i();
    }

    public void a(wz $$0) {
        try {
            c.info("Disconnecting {}: {}", (Object)this.e(), (Object)$$0.getString());
            this.g.a(new ait($$0));
            this.g.a($$0);
        }
        catch (Exception $$1) {
            c.error("Error whilst disconnecting player", (Throwable)$$1);
        }
    }

    private boolean a(GameProfile $$0) {
        return this.f.ah().a($$0.getId()) != null;
    }

    @Override
    public void a(vv $$0) {
        c.info("{} lost connection: {}", (Object)this.e(), (Object)$$0.a().getString());
    }

    public String e() {
        String $$0 = this.g.a(this.f.bn());
        if (this.j != null) {
            return this.j + " (" + $$0 + ")";
        }
        return $$0;
    }

    @Override
    public void a(aiy $$0) {
        Validate.validState((this.h == a.a ? 1 : 0) != 0, (String)"Unexpected hello packet", (Object[])new Object[0]);
        Validate.validState((boolean)azl.f($$0.b()), (String)"Invalid characters in username", (Object[])new Object[0]);
        this.j = $$0.b();
        GameProfile $$1 = this.f.S();
        if ($$1 != null && this.j.equalsIgnoreCase($$1.getName())) {
            this.b($$1);
            return;
        }
        if (this.f.Z() && !this.g.e()) {
            this.h = a.b;
            this.g.a(new air("", this.f.Q().getPublic().getEncoded(), this.e, true));
        } else {
            this.b(kg.b(this.j));
        }
    }

    void b(GameProfile $$0) {
        this.k = $$0;
        this.h = a.e;
    }

    private void c(GameProfile $$0) {
        aur $$1 = this.f.ah();
        wz $$2 = $$1.a(this.g.d(), $$0);
        if ($$2 != null) {
            this.a($$2);
        } else {
            boolean $$3;
            if (this.f.aA() >= 0 && !this.g.e()) {
                this.g.a(new ais(this.f.aA()), wg.a(() -> this.g.a(this.f.aA(), true)));
            }
            if ($$3 = $$1.e($$0)) {
                this.h = a.f;
            } else {
                this.d($$0);
            }
        }
    }

    private void d(GameProfile $$0) {
        this.h = a.g;
        this.g.a(new aiq($$0, true));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void a(aiz $$0) {
        void $$7;
        Validate.validState((this.h == a.b ? 1 : 0) != 0, (String)"Unexpected key packet", (Object[])new Object[0]);
        try {
            PrivateKey $$1 = this.f.Q().getPrivate();
            if (!$$0.a(this.e, $$1)) {
                throw new IllegalStateException("Protocol error");
            }
            SecretKey $$2 = $$0.a($$1);
            Cipher $$3 = axl.a(2, $$2);
            Cipher $$4 = axl.a(1, $$2);
            String $$5 = new BigInteger(axl.a("", this.f.Q().getPublic(), $$2)).toString(16);
            this.h = a.c;
            this.g.a($$3, $$4);
        }
        catch (axm $$6) {
            throw new IllegalStateException("Protocol error", $$6);
        }
        Thread $$8 = new Thread("User Authenticator #" + b.incrementAndGet(), (String)$$7){
            final /* synthetic */ String a;
            {
                this.a = string;
                super($$1);
            }

            @Override
            public void run() {
                String $$0 = Objects.requireNonNull(arw.this.j, "Player name not initialized");
                try {
                    ProfileResult $$1 = arw.this.f.ar().hasJoinedServer($$0, this.a, this.a());
                    if ($$1 != null) {
                        GameProfile $$2 = $$1.profile();
                        c.info("UUID of player {} is {}", (Object)$$2.getName(), (Object)$$2.getId());
                        arw.this.b($$2);
                    } else if (arw.this.f.T()) {
                        c.warn("Failed to verify username but will let them in anyway!");
                        arw.this.b(kg.b($$0));
                    } else {
                        arw.this.a(wz.c("multiplayer.disconnect.unverified_username"));
                        c.error("Username '{}' tried to join with an invalid session", (Object)$$0);
                    }
                }
                catch (AuthenticationUnavailableException $$3) {
                    if (arw.this.f.T()) {
                        c.warn("Authentication servers are down but will let them in anyway!");
                        arw.this.b(kg.b($$0));
                    }
                    arw.this.a(wz.c("multiplayer.disconnect.authservers_down"));
                    c.error("Couldn't verify username because servers are unavailable");
                }
            }

            @Nullable
            private InetAddress a() {
                SocketAddress $$0 = arw.this.g.d();
                return arw.this.f.aa() && $$0 instanceof InetSocketAddress ? ((InetSocketAddress)$$0).getAddress() : null;
            }
        };
        $$8.setUncaughtExceptionHandler(new r(c));
        $$8.start();
    }

    @Override
    public void a(aix $$0) {
        this.a(arr.c);
    }

    @Override
    public void a(aja $$0) {
        Validate.validState((this.h == a.g ? 1 : 0) != 0, (String)"Unexpected login acknowledgement packet", (Object[])new Object[0]);
        this.g.a(abj.d);
        arj $$1 = arj.a(Objects.requireNonNull(this.k), this.m);
        ars $$2 = new ars(this.f, this.g, $$1);
        this.g.a(abj.b, $$2);
        $$2.l();
        this.h = a.h;
    }

    @Override
    public void a(o $$0, p $$1) {
        $$1.a("Login phase", () -> this.h.toString());
    }

    @Override
    public void a(abs $$0) {
        this.a(arr.c);
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        public static final /* enum */ a e = new a();
        public static final /* enum */ a f = new a();
        public static final /* enum */ a g = new a();
        public static final /* enum */ a h = new a();
        private static final /* synthetic */ a[] i;

        public static a[] values() {
            return (a[])i.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d, e, f, g, h};
        }

        static {
            i = arw$a.a();
        }
    }
}

