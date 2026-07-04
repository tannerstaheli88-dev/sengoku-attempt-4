/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fzt {
    private static final Logger j = LogUtils.getLogger();
    private static final int k = 1024;
    public String a;
    public String b;
    public wz c;
    public wz d;
    @Nullable
    public ajq.b e;
    public long f;
    public int g = ab.b().e();
    public wz h = wz.b(ab.b().c());
    public List<wz> i = Collections.emptyList();
    private a l = fzt$a.c;
    @Nullable
    private byte[] m;
    private c n;
    private b o = fzt$b.a;

    public fzt(String $$0, String $$1, c $$2) {
        this.a = $$0;
        this.b = $$1;
        this.n = $$2;
    }

    public ub a() {
        ub $$0 = new ub();
        $$0.a("name", this.a);
        $$0.a("ip", this.b);
        if (this.m != null) {
            $$0.a("icon", Base64.getEncoder().encodeToString(this.m));
        }
        if (this.l == fzt$a.a) {
            $$0.a("acceptTextures", true);
        } else if (this.l == fzt$a.b) {
            $$0.a("acceptTextures", false);
        }
        return $$0;
    }

    public a b() {
        return this.l;
    }

    public void a(a $$0) {
        this.l = $$0;
    }

    public static fzt a(ub $$0) {
        fzt $$1 = new fzt($$0.l("name"), $$0.l("ip"), fzt$c.c);
        if ($$0.b("icon", 8)) {
            try {
                byte[] $$2 = Base64.getDecoder().decode($$0.l("icon"));
                $$1.a(fzt.b($$2));
            }
            catch (IllegalArgumentException $$3) {
                j.warn("Malformed base64 server icon", (Throwable)$$3);
            }
        }
        if ($$0.b("acceptTextures", 1)) {
            if ($$0.q("acceptTextures")) {
                $$1.a(fzt$a.a);
            } else {
                $$1.a(fzt$a.b);
            }
        } else {
            $$1.a(fzt$a.c);
        }
        return $$1;
    }

    @Nullable
    public byte[] c() {
        return this.m;
    }

    public void a(@Nullable byte[] $$0) {
        this.m = $$0;
    }

    public boolean d() {
        return this.n == fzt$c.a;
    }

    public boolean e() {
        return this.n == fzt$c.b;
    }

    public c f() {
        return this.n;
    }

    public void a(fzt $$0) {
        this.b = $$0.b;
        this.a = $$0.a;
        this.m = $$0.m;
    }

    public void b(fzt $$0) {
        this.a($$0);
        this.a($$0.b());
        this.n = $$0.n;
    }

    public b g() {
        return this.o;
    }

    public void a(b $$0) {
        this.o = $$0;
    }

    @Nullable
    public static byte[] b(@Nullable byte[] $$0) {
        if ($$0 != null) {
            try {
                ayt $$1 = ayt.a($$0);
                if ($$1.a() <= 1024 && $$1.b() <= 1024) {
                    return $$0;
                }
            }
            catch (IOException $$2) {
                j.warn("Failed to decode server icon", (Throwable)$$2);
            }
        }
        return null;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a("enabled");
        public static final /* enum */ a b = new a("disabled");
        public static final /* enum */ a c = new a("prompt");
        private final wz d;
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0) {
            this.d = wz.c("addServer.resourcePack." + $$0);
        }

        public wz a() {
            return this.d;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b, c};
        }

        static {
            e = fzt$a.b();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b();
        public static final /* enum */ b b = new b();
        public static final /* enum */ b c = new b();
        public static final /* enum */ b d = new b();
        public static final /* enum */ b e = new b();
        private static final /* synthetic */ b[] f;

        public static b[] values() {
            return (b[])f.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, e};
        }

        static {
            f = fzt$b.a();
        }
    }

    public static final class c
    extends Enum<c> {
        public static final /* enum */ c a = new c();
        public static final /* enum */ c b = new c();
        public static final /* enum */ c c = new c();
        private static final /* synthetic */ c[] d;

        public static c[] values() {
            return (c[])d.clone();
        }

        public static c valueOf(String $$0) {
            return Enum.valueOf(c.class, $$0);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c};
        }

        static {
            d = fzt$c.a();
        }
    }
}

