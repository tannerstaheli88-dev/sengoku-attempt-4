/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class ftl {
    private static final wz a = wz.c("selectWorld.newWorld");
    private final List<Consumer<ftl>> b = new ArrayList<Consumer<ftl>>();
    private String c = a.getString();
    private a d = ftl$a.a;
    private bqo e = bqo.c;
    @Nullable
    private Boolean f;
    private String g;
    private boolean h;
    private boolean i;
    private final Path j;
    private String k;
    private ftk l;
    private b m;
    private final List<b> n = new ArrayList<b>();
    private final List<b> o = new ArrayList<b>();
    private dcs p = new dcs();

    public ftl(Path $$0, ftk $$1, Optional<akq<ejg>> $$2, OptionalLong $$3) {
        this.j = $$0;
        this.l = $$1;
        this.m = new b(ftl.a($$1, $$2).orElse(null));
        this.r();
        this.g = $$3.isPresent() ? Long.toString($$3.getAsLong()) : "";
        this.h = $$1.c().c();
        this.i = $$1.c().d();
        this.k = this.c(this.c);
    }

    public void a(Consumer<ftl> $$0) {
        this.b.add($$0);
    }

    public void a() {
        boolean $$12;
        boolean $$0 = this.j();
        if ($$0 != this.l.c().d()) {
            this.l = this.l.a($$1 -> $$1.a($$0));
        }
        if (($$12 = this.i()) != this.l.c().c()) {
            this.l = this.l.a($$1 -> $$1.b($$12));
        }
        for (Consumer<ftl> $$2 : this.b) {
            $$2.accept(this);
        }
    }

    public void a(String $$0) {
        this.c = $$0;
        this.k = this.c($$0);
        this.a();
    }

    private String c(String $$0) {
        String $$1 = $$0.trim();
        try {
            return v.a(this.j, !$$1.isEmpty() ? $$1 : a.getString(), "");
        }
        catch (Exception exception) {
            try {
                return v.a(this.j, "World", "");
            }
            catch (IOException $$2) {
                throw new RuntimeException("Could not create save folder", $$2);
            }
        }
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.k;
    }

    public void a(a $$0) {
        this.d = $$0;
        this.a();
    }

    public a d() {
        if (this.l()) {
            return ftl$a.d;
        }
        return this.d;
    }

    public void a(bqo $$0) {
        this.e = $$0;
        this.a();
    }

    public bqo e() {
        if (this.f()) {
            return bqo.d;
        }
        return this.e;
    }

    public boolean f() {
        return this.d() == ftl$a.b;
    }

    public void a(boolean $$0) {
        this.f = $$0;
        this.a();
    }

    public boolean g() {
        if (this.l()) {
            return true;
        }
        if (this.f()) {
            return false;
        }
        if (this.f == null) {
            return this.d() == ftl$a.c;
        }
        return this.f;
    }

    public void b(String $$02) {
        this.g = $$02;
        this.l = this.l.a($$0 -> $$0.a(dzw.a(this.h())));
        this.a();
    }

    public String h() {
        return this.g;
    }

    public void b(boolean $$0) {
        this.h = $$0;
        this.a();
    }

    public boolean i() {
        if (this.l()) {
            return false;
        }
        return this.h;
    }

    public void c(boolean $$0) {
        this.i = $$0;
        this.a();
    }

    public boolean j() {
        if (this.l() || this.f()) {
            return false;
        }
        return this.i;
    }

    public void a(ftk $$0) {
        this.l = $$0;
        this.r();
        this.a();
    }

    public ftk k() {
        return this.l;
    }

    public void a(ftk.a $$0) {
        this.l = this.l.a($$0);
        this.a();
    }

    protected boolean a(ddr $$0) {
        ddr $$1 = this.l.h();
        if ($$1.a().a().equals($$0.a().a()) && $$1.b().equals($$0.b())) {
            this.l = new ftk(this.l.c(), this.l.d(), this.l.e(), this.l.f(), this.l.g(), $$0);
            return true;
        }
        return false;
    }

    public boolean l() {
        return this.l.e().c();
    }

    public void a(b $$0) {
        this.m = $$0;
        jm<ejg> $$12 = $$0.c();
        if ($$12 != null) {
            this.a(($$1, $$2) -> ((ejg)$$12.a()).a());
        }
    }

    public b m() {
        return this.m;
    }

    @Nullable
    public fth n() {
        jm<ejg> $$0 = this.m().c();
        return $$0 != null ? fth.a.get($$0.e()) : null;
    }

    public List<b> o() {
        return this.n;
    }

    public List<b> p() {
        return this.o;
    }

    private void r() {
        jz<ejg> $$0 = this.k().a().d(lu.aY);
        this.n.clear();
        this.n.addAll(ftl.a($$0, awy.a).orElseGet(() -> $$0.i().map(b::new).toList()));
        this.o.clear();
        this.o.addAll((Collection<b>)ftl.a($$0, awy.b).orElse(this.n));
        jm<ejg> $$1 = this.m.c();
        if ($$1 != null) {
            this.m = ftl.a(this.k(), $$1.e()).map(b::new).orElse(this.n.get(0));
        }
    }

    private static Optional<jm<ejg>> a(ftk $$0, Optional<akq<ejg>> $$12) {
        return $$12.flatMap($$1 -> $$0.a().d(lu.aY).b((akq<ejg>)$$1));
    }

    private static Optional<List<b>> a(jz<ejg> $$02, awu<ejg> $$1) {
        return $$02.b($$1).map($$0 -> $$0.a().map(b::new).toList()).filter($$0 -> !$$0.isEmpty());
    }

    public void a(dcs $$0) {
        this.p = $$0;
        this.a();
    }

    public dcs q() {
        return this.p;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a("survival", dct.a);
        public static final /* enum */ a b = new a("hardcore", dct.a);
        public static final /* enum */ a c = new a("creative", dct.b);
        public static final /* enum */ a d = new a("spectator", dct.d);
        public final dct e;
        public final wz f;
        private final wz g;
        private static final /* synthetic */ a[] h;

        public static a[] values() {
            return (a[])h.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, dct $$1) {
            this.e = $$1;
            this.f = wz.c("selectWorld.gameMode." + $$0);
            this.g = wz.c("selectWorld.gameMode." + $$0 + ".info");
        }

        public wz a() {
            return this.g;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b, c, d};
        }

        static {
            h = ftl$a.b();
        }
    }

    public record b(@Nullable jm<ejg> a) {
        @Nullable
        private final jm<ejg> a;
        private static final wz b = wz.c("generator.custom");

        public wz a() {
            return Optional.ofNullable(this.a).flatMap(jm::e).map($$0 -> wz.c($$0.a().h("generator"))).orElse(b);
        }

        public boolean b() {
            return Optional.ofNullable(this.a).flatMap(jm::e).filter($$0 -> $$0.equals(ejh.d)).isPresent();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "preset", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "preset", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "preset", "a"}, this, $$0);
        }

        @Nullable
        public jm<ejg> c() {
            return this.a;
        }
    }
}

