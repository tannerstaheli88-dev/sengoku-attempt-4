/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet
 *  javax.annotation.Nullable
 */
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;

public class fsv
extends fis<fst> {
    private final fsw a;
    private final List<fst> m = Lists.newArrayList();
    @Nullable
    private String n;

    public fsv(fsw $$0, fgo $$1, int $$2, int $$3, int $$4, int $$5) {
        super($$1, $$2, $$3, $$4, $$5);
        this.a = $$0;
    }

    @Override
    protected void b(fhz $$0) {
    }

    @Override
    protected void a(fhz $$0) {
    }

    @Override
    protected void c(fhz $$0) {
        $$0.c(this.D(), this.E() + 4, this.F(), this.G());
    }

    public void a(Collection<UUID> $$0, double $$1, boolean $$2) {
        HashMap<UUID, fst> $$3 = new HashMap<UUID, fst>();
        this.a($$0, $$3);
        this.a($$3, $$2);
        this.a($$3.values(), $$1);
    }

    private void a(Collection<UUID> $$0, Map<UUID, fst> $$1) {
        fzg $$2 = this.c.s.h;
        for (UUID $$3 : $$0) {
            fzq $$4 = $$2.a($$3);
            if ($$4 == null) continue;
            boolean $$5 = $$4.d();
            $$1.put($$3, new fst(this.c, this.a, $$3, $$4.a().getName(), $$4::g, $$5));
        }
    }

    private void a(Map<UUID, fst> $$0, boolean $$12) {
        Collection<GameProfile> $$2 = fsv.a(this.c.aX().b());
        for (GameProfile $$3 : $$2) {
            fst $$5;
            if ($$12) {
                fst $$4 = $$0.computeIfAbsent($$3.getId(), $$1 -> {
                    fst $$2 = new fst(this.c, this.a, $$3.getId(), $$3.getName(), this.c.am().a($$3), true);
                    $$2.c(true);
                    return $$2;
                });
            } else {
                $$5 = $$0.get($$3.getId());
                if ($$5 == null) continue;
            }
            $$5.d(true);
        }
    }

    private static Collection<GameProfile> a(gaa $$0) {
        ObjectLinkedOpenHashSet $$1 = new ObjectLinkedOpenHashSet();
        for (int $$2 = $$0.b(); $$2 >= $$0.a(); --$$2) {
            gad.a $$4;
            gac $$3 = $$0.b($$2);
            if (!($$3 instanceof gad.a) || !($$4 = (gad.a)$$3).g().i()) continue;
            $$1.add($$4.f());
        }
        return $$1;
    }

    private void J() {
        this.m.sort(Comparator.comparing($$0 -> {
            if (this.c.b($$0.d())) {
                return 0;
            }
            if (this.c.aX().a($$0.d())) {
                return 1;
            }
            if ($$0.d().version() == 2) {
                return 4;
            }
            if ($$0.j()) {
                return 2;
            }
            return 3;
        }).thenComparing($$0 -> {
            int $$1;
            if (!$$0.c().isBlank() && (($$1 = $$0.c().codePointAt(0)) == 95 || $$1 >= 97 && $$1 <= 122 || $$1 >= 65 && $$1 <= 90 || $$1 >= 48 && $$1 <= 57)) {
                return 0;
            }
            return 1;
        }).thenComparing(fst::c, String::compareToIgnoreCase));
    }

    private void a(Collection<fst> $$0, double $$1) {
        this.m.clear();
        this.m.addAll($$0);
        this.J();
        this.K();
        this.a(this.m);
        this.b($$1);
    }

    private void K() {
        if (this.n != null) {
            this.m.removeIf($$0 -> !$$0.c().toLowerCase(Locale.ROOT).contains(this.n));
            this.a(this.m);
        }
    }

    @Override
    public void a(String $$0) {
        this.n = $$0;
    }

    public boolean c() {
        return this.m.isEmpty();
    }

    public void a(fzq $$0, fsw.a $$1) {
        UUID $$2 = $$0.a().getId();
        for (fst $$3 : this.m) {
            if (!$$3.d().equals($$2)) continue;
            $$3.c(false);
            return;
        }
        if (($$1 == fsw.a.a || this.c.aL().c($$2)) && (Strings.isNullOrEmpty((String)this.n) || $$0.a().getName().toLowerCase(Locale.ROOT).contains(this.n))) {
            boolean $$4 = $$0.d();
            fst $$5 = new fst(this.c, this.a, $$0.a().getId(), $$0.a().getName(), $$0::g, $$4);
            this.b($$5);
            this.m.add($$5);
        }
    }

    @Override
    public void a(UUID $$0) {
        for (fst $$1 : this.m) {
            if (!$$1.d().equals($$0)) continue;
            $$1.c(true);
            return;
        }
    }
}

