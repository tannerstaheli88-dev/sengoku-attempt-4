/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.StringUtils
 */
import java.nio.file.Path;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;

public class erg
implements Comparable<erg> {
    public static final wz a = wz.c("selectWorld.select");
    private final dda b;
    private final erh c;
    private final String d;
    private final boolean e;
    private final boolean f;
    private final boolean g;
    private final Path h;
    @Nullable
    private wz i;

    public erg(dda $$0, erh $$1, String $$2, boolean $$3, boolean $$4, boolean $$5, Path $$6) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
        this.e = $$3;
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return StringUtils.isEmpty((CharSequence)this.b.a()) ? this.d : this.b.a();
    }

    public Path c() {
        return this.h;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.g;
    }

    public long f() {
        return this.c.b();
    }

    public int a(erg $$0) {
        if (this.f() < $$0.f()) {
            return 1;
        }
        if (this.f() > $$0.f()) {
            return -1;
        }
        return this.d.compareTo($$0.d);
    }

    public dda g() {
        return this.b;
    }

    public dct h() {
        return this.b.b();
    }

    public boolean i() {
        return this.b.c();
    }

    public boolean j() {
        return this.b.e();
    }

    public xn k() {
        if (azl.b(this.c.c())) {
            return wz.c("selectWorld.versionUnknown");
        }
        return wz.b(this.c.c());
    }

    public erh l() {
        return this.c;
    }

    public boolean m() {
        return this.o().a();
    }

    public boolean n() {
        return this.o() == erg$a.b;
    }

    public a o() {
        ae $$0 = ab.b();
        int $$1 = $$0.d().c();
        int $$2 = this.c.d().c();
        if (!$$0.g() && $$2 < $$1) {
            return erg$a.c;
        }
        if ($$2 > $$1) {
            return erg$a.b;
        }
        return erg$a.a;
    }

    public boolean p() {
        return this.f;
    }

    public boolean q() {
        if (this.p() || this.d()) {
            return true;
        }
        return !this.r();
    }

    public boolean r() {
        return ab.b().d().a(this.c.d());
    }

    public wz s() {
        if (this.i == null) {
            this.i = this.z();
        }
        return this.i;
    }

    private wz z() {
        xn $$0;
        if (this.p()) {
            return wz.c("selectWorld.locked").a(n.m);
        }
        if (this.d()) {
            return wz.c("selectWorld.conversion").a(n.m);
        }
        if (!this.r()) {
            return wz.a("selectWorld.incompatible.info", this.k()).a(n.m);
        }
        xn xn2 = $$0 = this.i() ? wz.i().b(wz.c("gameMode.hardcore").b(-65536)) : wz.c("gameMode." + this.h().b());
        if (this.j()) {
            $$0.f(", ").b(wz.c("selectWorld.commands"));
        }
        if (this.e()) {
            $$0.f(", ").b(wz.c("selectWorld.experimental").a(n.o));
        }
        xn $$1 = this.k();
        xn $$2 = wz.b(", ").b(wz.c("selectWorld.version")).b(wy.v);
        if (this.m()) {
            $$2.b($$1.a(this.n() ? n.m : n.u));
        } else {
            $$2.b($$1);
        }
        $$0.b($$2);
        return $$0;
    }

    public wz t() {
        return a;
    }

    public boolean u() {
        return !this.q();
    }

    public boolean v() {
        return !this.d() && !this.p();
    }

    public boolean w() {
        return !this.q();
    }

    public boolean x() {
        return !this.q();
    }

    public boolean y() {
        return true;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((erg)object);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(false, false, "");
        public static final /* enum */ a b = new a(true, true, "downgrade");
        public static final /* enum */ a c = new a(true, false, "snapshot");
        private final boolean d;
        private final boolean e;
        private final String f;
        private static final /* synthetic */ a[] g;

        public static a[] values() {
            return (a[])g.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(boolean $$0, boolean $$1, String $$2) {
            this.d = $$0;
            this.e = $$1;
            this.f = $$2;
        }

        public boolean a() {
            return this.d;
        }

        public boolean b() {
            return this.e;
        }

        public String c() {
            return this.f;
        }

        private static /* synthetic */ a[] d() {
            return new a[]{a, b, c};
        }

        static {
            g = erg$a.d();
        }
    }

    public static class b
    extends erg {
        private static final wz b = wz.c("recover_world.warning").a($$0 -> $$0.a(-65536));
        private static final wz c = wz.c("recover_world.button");
        private final long d;

        public b(String $$0, Path $$1, long $$2) {
            super(null, null, $$0, false, false, false, $$1);
            this.d = $$2;
        }

        @Override
        public String b() {
            return this.a();
        }

        @Override
        public wz s() {
            return b;
        }

        @Override
        public long f() {
            return this.d;
        }

        @Override
        public boolean q() {
            return false;
        }

        @Override
        public wz t() {
            return c;
        }

        @Override
        public boolean u() {
            return true;
        }

        @Override
        public boolean v() {
            return false;
        }

        @Override
        public boolean w() {
            return false;
        }

        @Override
        public boolean x() {
            return false;
        }

        @Override
        public /* synthetic */ int compareTo(Object object) {
            return super.a((erg)object);
        }
    }

    public static class c
    extends erg {
        private static final wz b = wz.c("symlink_warning.more_info");
        private static final wz c = wz.c("symlink_warning.title").b(-65536);

        public c(String $$0, Path $$1) {
            super(null, null, $$0, false, false, false, $$1);
        }

        @Override
        public String b() {
            return this.a();
        }

        @Override
        public wz s() {
            return c;
        }

        @Override
        public long f() {
            return -1L;
        }

        @Override
        public boolean q() {
            return false;
        }

        @Override
        public wz t() {
            return b;
        }

        @Override
        public boolean u() {
            return true;
        }

        @Override
        public boolean v() {
            return false;
        }

        @Override
        public boolean w() {
            return false;
        }

        @Override
        public boolean x() {
            return false;
        }

        @Override
        public /* synthetic */ int compareTo(Object object) {
            return super.a((erg)object);
        }
    }
}

