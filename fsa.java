/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet
 *  it.unimi.dsi.fastutil.objects.ObjectSet
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;

public class fsa
implements ake<cyw>,
fjp,
fki,
fmg,
fsf {
    public static final fjz a = new fjz(akr.b("recipe_book/button"), akr.b("recipe_book/button_highlighted"));
    private static final fjz i = new fjz(akr.b("recipe_book/filter_enabled"), akr.b("recipe_book/filter_disabled"), akr.b("recipe_book/filter_enabled_highlighted"), akr.b("recipe_book/filter_disabled_highlighted"));
    protected static final akr b = akr.b("textures/gui/recipe_book.png");
    private static final wz j = wz.c("gui.recipebook.search_hint").a(n.u).a(n.h);
    public static final int c = 147;
    public static final int d = 166;
    private static final int k = 86;
    private static final wz l = wz.c("gui.recipebook.toggleRecipes.craftable");
    private static final wz m = wz.c("gui.recipebook.toggleRecipes.all");
    private int n;
    private int o;
    private int p;
    protected final fry e = new fry();
    private final List<fsc> q = Lists.newArrayList();
    @Nullable
    private fsc r;
    protected fjs f;
    protected cri<?, ?> g;
    protected fgo h;
    @Nullable
    private fiv s;
    private String u = "";
    private fga v;
    private final fsb w = new fsb();
    private final cnb x = new cnb();
    private int y;
    private boolean z;
    private boolean A;
    private boolean B;

    public void a(int $$0, int $$1, fgo $$2, boolean $$3, cri<?, ?> $$4) {
        this.h = $$2;
        this.o = $$0;
        this.p = $$1;
        this.g = $$4;
        this.B = $$3;
        $$2.s.cd = $$4;
        this.v = $$2.s.m();
        this.y = $$2.s.fY().l();
        this.A = this.k();
        if (this.A) {
            this.d();
        }
    }

    public void d() {
        this.n = this.B ? 0 : 86;
        int $$02 = (this.o - 147) / 2 - this.n;
        int $$1 = (this.p - 166) / 2;
        this.x.a();
        this.h.s.fY().a(this.x);
        this.g.a(this.x);
        String $$2 = this.s != null ? this.s.a() : "";
        this.s = new fiv(this.h.h, $$02 + 25, $$1 + 13, 81, this.h.h.b + 5, wz.c("itemGroup.search"));
        this.s.f(50);
        this.s.g(true);
        this.s.g(0xFFFFFF);
        this.s.a($$2);
        this.s.c(j);
        this.w.a(this.h, $$02, $$1);
        this.w.a(this);
        this.f = new fjs($$02 + 110, $$1 + 12, 26, 16, this.v.a(this.g));
        this.b();
        this.a();
        this.q.clear();
        for (fgw $$3 : fgw.a(this.g.t())) {
            this.q.add(new fsc($$3));
        }
        if (this.r != null) {
            this.r = this.q.stream().filter($$0 -> $$0.b().equals((Object)this.r.b())).findFirst().orElse(null);
        }
        if (this.r == null) {
            this.r = this.q.get(0);
        }
        this.r.b(true);
        this.c(false);
        this.l();
    }

    private void b() {
        this.f.a(this.f.a() ? fjx.a(this.c()) : fjx.a(m));
    }

    protected void a() {
        this.f.a(i);
    }

    public int a(int $$0, int $$1) {
        int $$3;
        if (this.f() && !this.B) {
            int $$2 = 177 + ($$0 - $$1 - 200) / 2;
        } else {
            $$3 = ($$0 - $$1) / 2;
        }
        return $$3;
    }

    public void e() {
        this.b(!this.f());
    }

    public boolean f() {
        return this.A;
    }

    private boolean k() {
        return this.v.a(this.g.t());
    }

    protected void b(boolean $$0) {
        if ($$0) {
            this.d();
        }
        this.A = $$0;
        this.v.a(this.g.t(), $$0);
        if (!$$0) {
            this.w.c();
        }
        this.j();
    }

    public void a(@Nullable crq $$0) {
        if ($$0 != null && $$0.d < this.g.p()) {
            this.e.a();
            if (this.f()) {
                this.m();
            }
        }
    }

    private void c(boolean $$02) {
        fzg $$4;
        List<fse> $$1 = this.v.a(this.r.b());
        $$1.forEach($$0 -> $$0.a(this.x, this.g.n(), this.g.o(), this.v));
        ArrayList $$2 = Lists.newArrayList($$1);
        $$2.removeIf($$0 -> !$$0.b());
        $$2.removeIf($$0 -> !$$0.d());
        String $$3 = this.s.a();
        if (!$$3.isEmpty() && ($$4 = this.h.L()) != null) {
            ObjectLinkedOpenHashSet $$5 = new ObjectLinkedOpenHashSet($$4.B().b().search($$3.toLowerCase(Locale.ROOT)));
            $$2.removeIf(arg_0 -> fsa.a((ObjectSet)$$5, arg_0));
        }
        if (this.v.a(this.g)) {
            $$2.removeIf($$0 -> !$$0.c());
        }
        this.w.a($$2, $$02);
    }

    private void l() {
        int $$0 = (this.o - 147) / 2 - this.n - 30;
        int $$1 = (this.p - 166) / 2 + 3;
        int $$2 = 27;
        int $$3 = 0;
        for (fsc $$4 : this.q) {
            fgw $$5 = $$4.b();
            if ($$5 == fgw.a || $$5 == fgw.f) {
                $$4.k = true;
                $$4.c($$0, $$1 + 27 * $$3++);
                continue;
            }
            if (!$$4.a(this.v)) continue;
            $$4.c($$0, $$1 + 27 * $$3++);
            $$4.a(this.h);
        }
    }

    public void h() {
        boolean $$0 = this.k();
        if (this.f() != $$0) {
            this.b($$0);
        }
        if (!this.f()) {
            return;
        }
        if (this.y != this.h.s.fY().l()) {
            this.m();
            this.y = this.h.s.fY().l();
        }
    }

    private void m() {
        this.x.a();
        this.h.s.fY().a(this.x);
        this.g.a(this.x);
        this.c(false);
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        if (!this.f()) {
            return;
        }
        $$0.c().a();
        $$0.c().a(0.0f, 0.0f, 100.0f);
        int $$4 = (this.o - 147) / 2 - this.n;
        int $$5 = (this.p - 166) / 2;
        $$0.a(b, $$4, $$5, 1, 1, 147, 166);
        this.s.a($$0, $$1, $$2, $$3);
        for (fsc $$6 : this.q) {
            $$6.a($$0, $$1, $$2, $$3);
        }
        this.f.a($$0, $$1, $$2, $$3);
        this.w.a($$0, $$4, $$5, $$1, $$2, $$3);
        $$0.c().b();
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4) {
        if (!this.f()) {
            return;
        }
        this.w.a($$0, $$3, $$4);
        this.b($$0, $$1, $$2, $$3, $$4);
    }

    protected wz c() {
        return l;
    }

    private void b(fhz $$0, int $$1, int $$2, int $$3, int $$4) {
        cuq $$5 = null;
        for (int $$6 = 0; $$6 < this.e.b(); ++$$6) {
            fry.a $$7 = this.e.a($$6);
            int $$8 = $$7.a() + $$1;
            int $$9 = $$7.b() + $$2;
            if ($$3 < $$8 || $$4 < $$9 || $$3 >= $$8 + 16 || $$4 >= $$9 + 16) continue;
            $$5 = $$7.c();
        }
        if ($$5 != null && this.h.y != null) {
            $$0.a(this.h.h, fod.a(this.h, $$5), $$3, $$4);
        }
    }

    public void a(fhz $$0, int $$1, int $$2, boolean $$3, float $$4) {
        this.e.a($$0, this.h, $$1, $$2, $$3, $$4);
    }

    @Override
    public boolean a(double $$0, double $$1, int $$2) {
        if (!this.f() || this.h.s.R_()) {
            return false;
        }
        if (this.w.a($$0, $$1, $$2, (this.o - 147) / 2 - this.n, (this.p - 166) / 2, 147, 166)) {
            czb<?> $$3 = this.w.a();
            fse $$4 = this.w.b();
            if ($$3 != null && $$4 != null) {
                if (!$$4.a($$3) && this.e.c() == $$3) {
                    return false;
                }
                this.e.a();
                this.h.q.a(this.h.s.cd.j, $$3, fod.s());
                if (!this.p()) {
                    this.b(false);
                }
            }
            return true;
        }
        if (this.s.a($$0, $$1, $$2)) {
            this.s.a(true);
            return true;
        }
        this.s.a(false);
        if (this.f.a($$0, $$1, $$2)) {
            boolean $$5 = this.n();
            this.f.b($$5);
            this.b();
            this.j();
            this.c(false);
            return true;
        }
        for (fsc $$6 : this.q) {
            if (!$$6.a($$0, $$1, $$2)) continue;
            if (this.r != $$6) {
                if (this.r != null) {
                    this.r.b(false);
                }
                this.r = $$6;
                this.r.b(true);
                this.c(true);
            }
            return true;
        }
        return false;
    }

    private boolean n() {
        crj $$0 = this.g.t();
        boolean $$1 = !this.v.b($$0);
        this.v.b($$0, $$1);
        return $$1;
    }

    public boolean a(double $$0, double $$1, int $$2, int $$3, int $$4, int $$5, int $$6) {
        if (!this.f()) {
            return true;
        }
        boolean $$7 = $$0 < (double)$$2 || $$1 < (double)$$3 || $$0 >= (double)($$2 + $$4) || $$1 >= (double)($$3 + $$5);
        boolean $$8 = (double)($$2 - 147) < $$0 && $$0 < (double)$$2 && (double)$$3 < $$1 && $$1 < (double)($$3 + $$5);
        return $$7 && !$$8 && !this.r.B();
    }

    @Override
    public boolean a(int $$0, int $$1, int $$2) {
        this.z = false;
        if (!this.f() || this.h.s.R_()) {
            return false;
        }
        if ($$0 == 256 && !this.p()) {
            this.b(false);
            return true;
        }
        if (this.s.a($$0, $$1, $$2)) {
            this.o();
            return true;
        }
        if (this.s.aO_() && this.s.i() && $$0 != 256) {
            return true;
        }
        if (this.h.m.J.a($$0, $$1) && !this.s.aO_()) {
            this.z = true;
            this.s.a(true);
            return true;
        }
        return false;
    }

    @Override
    public boolean c(int $$0, int $$1, int $$2) {
        this.z = false;
        return fki.super.c($$0, $$1, $$2);
    }

    @Override
    public boolean a(char $$0, int $$1) {
        if (this.z) {
            return false;
        }
        if (!this.f() || this.h.s.R_()) {
            return false;
        }
        if (this.s.a($$0, $$1)) {
            this.o();
            return true;
        }
        return fki.super.a($$0, $$1);
    }

    @Override
    public boolean c(double $$0, double $$1) {
        return false;
    }

    @Override
    public void a(boolean $$0) {
    }

    @Override
    public boolean aO_() {
        return false;
    }

    private void o() {
        String $$0 = this.s.a().toLowerCase(Locale.ROOT);
        this.a($$0);
        if (!$$0.equals(this.u)) {
            this.c(false);
            this.u = $$0;
        }
    }

    private void a(String $$0) {
        if ("excitedze".equals($$0)) {
            grt $$1 = this.h.ag();
            String $$2 = "en_pt";
            grs $$3 = $$1.b("en_pt");
            if ($$3 == null || $$1.a().equals("en_pt")) {
                return;
            }
            $$1.a("en_pt");
            this.h.m.ac = "en_pt";
            this.h.l();
            this.h.m.aw();
        }
    }

    private boolean p() {
        return this.n == 86;
    }

    public void i() {
        this.l();
        if (this.f()) {
            this.c(false);
        }
    }

    @Override
    public void a(List<czb<?>> $$0) {
        for (czb<?> $$1 : $$0) {
            this.h.s.a($$1);
        }
    }

    public void a(czb<?> $$0, List<crq> $$1) {
        cuq $$2 = $$0.b().a(this.h.r.H_());
        this.e.a($$0);
        this.e.a(cyw.a($$2), $$1.get((int)0).e, $$1.get((int)0).f);
        this.a(this.g.n(), this.g.o(), this.g.m(), $$0, $$0.b().a().iterator(), 0);
    }

    @Override
    public void a(cyw $$0, int $$1, int $$2, int $$3, int $$4) {
        if (!$$0.c()) {
            crq $$5 = (crq)this.g.i.get($$1);
            this.e.a($$0, $$5.e, $$5.f);
        }
    }

    protected void j() {
        if (this.h.L() != null) {
            crj $$0 = this.g.t();
            boolean $$1 = this.v.a().a($$0);
            boolean $$2 = this.v.a().b($$0);
            this.h.L().b(new ahp($$0, $$1, $$2));
        }
    }

    @Override
    public fmg.a u() {
        return this.A ? fmg.a.b : fmg.a.a;
    }

    @Override
    public void b(fmi $$0) {
        ArrayList $$12 = Lists.newArrayList();
        this.w.a((fik $$1) -> {
            if ($$1.C()) {
                $$12.add($$1);
            }
        });
        $$12.add(this.s);
        $$12.add(this.f);
        $$12.addAll(this.q);
        fod.b $$2 = fod.a($$12, null);
        if ($$2 != null) {
            $$2.a.b($$0.a());
        }
    }

    private static /* synthetic */ boolean a(ObjectSet $$0, fse $$1) {
        return !$$0.contains((Object)$$1);
    }
}

