/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationException
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 *  com.mojang.authlib.exceptions.ForcedUsernameChangeException
 *  com.mojang.authlib.exceptions.InsufficientPrivilegesException
 *  com.mojang.authlib.exceptions.InvalidCredentialsException
 *  com.mojang.authlib.exceptions.UserBannedException
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.exceptions.ForcedUsernameChangeException;
import com.mojang.authlib.exceptions.InsufficientPrivilegesException;
import com.mojang.authlib.exceptions.InvalidCredentialsException;
import com.mojang.authlib.exceptions.UserBannedException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.logging.LogUtils;
import java.math.BigInteger;
import java.security.PublicKey;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import net.minecraft.client.ClientBrandRetriever;
import org.slf4j.Logger;

public class fze
implements aio {
    private static final Logger a = LogUtils.getLogger();
    private final fgo b;
    @Nullable
    private final fzt c;
    @Nullable
    private final fod d;
    private final Consumer<wz> e;
    private final vt f;
    private final boolean g;
    @Nullable
    private final Duration h;
    @Nullable
    private String i;
    private final Map<akr, byte[]> j;
    private final boolean k;
    private final AtomicReference<a> l = new AtomicReference<a>(fze$a.a);

    public fze(vt $$0, fgo $$1, @Nullable fzt $$2, @Nullable fod $$3, boolean $$4, @Nullable Duration $$5, Consumer<wz> $$6, @Nullable fzy $$7) {
        this.f = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
        this.e = $$6;
        this.g = $$4;
        this.h = $$5;
        this.j = $$7 != null ? new HashMap<akr, byte[]>($$7.a()) : new HashMap();
        this.k = $$7 != null;
    }

    private void a(a $$0) {
        a $$12 = this.l.updateAndGet($$1 -> {
            if (!$$0.f.contains($$1)) {
                throw new IllegalStateException("Tried to switch to " + String.valueOf((Object)$$0) + " from " + String.valueOf($$1) + ", but expected one of " + String.valueOf($$0.f));
            }
            return $$0;
        });
        this.e.accept($$12.e);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void a(air $$0) {
        this.a(fze$a.b);
        try {
            SecretKey $$1 = axl.a();
            PublicKey $$2 = $$0.e();
            String $$3 = new BigInteger(axl.a($$0.b(), $$2, $$1)).toString(16);
            Cipher $$4 = axl.a(2, $$1);
            Cipher $$5 = axl.a(1, $$1);
            byte[] $$6 = $$0.f();
            aiz $$7 = new aiz($$1, $$2, $$6);
        }
        catch (Exception $$8) {
            throw new IllegalStateException("Protocol error", $$8);
        }
        if ($$0.g()) {
            void $$11;
            ad.h().submit(() -> this.a((String)$$11, (aiz)$$12, (Cipher)$$9, (Cipher)$$10));
        } else {
            this.a((aiz)$$12, (Cipher)$$9, (Cipher)$$10);
        }
    }

    private void a(aiz $$0, Cipher $$1, Cipher $$2) {
        this.a(fze$a.c);
        this.f.a($$0, wg.a(() -> this.f.a($$1, $$2)));
    }

    @Nullable
    private wz b(String $$0) {
        try {
            this.d().joinServer(this.b.X().b(), this.b.X().d(), $$0);
        }
        catch (AuthenticationUnavailableException $$1) {
            return wz.a("disconnect.loginFailedInfo", wz.c("disconnect.loginFailedInfo.serversUnavailable"));
        }
        catch (InvalidCredentialsException $$2) {
            return wz.a("disconnect.loginFailedInfo", wz.c("disconnect.loginFailedInfo.invalidSession"));
        }
        catch (InsufficientPrivilegesException $$3) {
            return wz.a("disconnect.loginFailedInfo", wz.c("disconnect.loginFailedInfo.insufficientPrivileges"));
        }
        catch (ForcedUsernameChangeException | UserBannedException $$4) {
            return wz.a("disconnect.loginFailedInfo", wz.c("disconnect.loginFailedInfo.userBanned"));
        }
        catch (AuthenticationException $$5) {
            return wz.a("disconnect.loginFailedInfo", new Object[]{$$5.getMessage()});
        }
        return null;
    }

    private MinecraftSessionService d() {
        return this.b.al();
    }

    @Override
    public void a(aiq $$0) {
        this.a(fze$a.d);
        GameProfile $$1 = $$0.b();
        this.f.a(abj.d, new fzd(this.b, this.f, new fzj($$1, this.b.u().a(this.g, this.h, this.i), fzh.a().a(), cpn.g, null, this.c, this.d, this.j, null, $$0.e(), Map.of(), alj.a)));
        this.f.a(aja.a);
        this.f.a(abj.b);
        this.f.a(new aab(new aah(ClientBrandRetriever.getClientModName())));
        this.f.a(new aaa(this.b.m.ax()));
    }

    @Override
    public void a(vv $$0) {
        wz $$1;
        wz wz2 = $$1 = this.k ? wy.q : wy.r;
        if (this.c != null && this.c.e()) {
            this.b.a(new gwm(this.d, $$1, $$0.a()));
        } else {
            this.b.a(new fnk(this.d, $$1, $$0));
        }
    }

    @Override
    public boolean c() {
        return this.f.i();
    }

    @Override
    public void a(ait $$0) {
        this.f.a($$0.b());
    }

    @Override
    public void a(ais $$0) {
        if (!this.f.e()) {
            this.f.a($$0.b(), false);
        }
    }

    @Override
    public void a(aip $$0) {
        this.e.accept(wz.c("connect.negotiating"));
        this.f.a(new aix($$0.b(), null));
    }

    public void a(@Nullable String $$0) {
        this.i = $$0;
    }

    @Override
    public void a(abp $$0) {
        this.f.a(new abs($$0.b(), this.j.get($$0.b())));
    }

    @Override
    public void a(o $$0, p $$1) {
        $$1.a("Server type", () -> this.c != null ? this.c.f().toString() : "<unknown>");
        $$1.a("Login phase", () -> this.l.get().toString());
    }

    private /* synthetic */ void a(String $$0, aiz $$1, Cipher $$2, Cipher $$3) {
        wz $$4 = this.b($$0);
        if ($$4 != null) {
            if (this.c != null && this.c.d()) {
                a.warn($$4.getString());
            } else {
                this.f.a($$4);
                return;
            }
        }
        this.a($$1, $$2, $$3);
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(wz.c("connect.connecting"), Set.of());
        public static final /* enum */ a b = new a(wz.c("connect.authorizing"), Set.of(a));
        public static final /* enum */ a c = new a(wz.c("connect.encrypting"), Set.of(b));
        public static final /* enum */ a d = new a(wz.c("connect.joining"), Set.of(c, a));
        final wz e;
        final Set<a> f;
        private static final /* synthetic */ a[] g;

        public static a[] values() {
            return (a[])g.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(wz $$0, Set<a> $$1) {
            this.e = $$0;
            this.f = $$1;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            g = fze$a.a();
        }
    }
}

