/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet
 */
import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class can {
    private static final cca a = new cca(Integer.MAX_VALUE, new cam(){

        @Override
        public boolean b() {
            return false;
        }
    }){

        @Override
        public boolean h() {
            return false;
        }
    };
    private final Map<cam.a, cca> b = new EnumMap<cam.a, cca>(cam.a.class);
    private final Set<cca> c = new ObjectLinkedOpenHashSet();
    private final Supplier<bnf> d;
    private final EnumSet<cam.a> e = EnumSet.noneOf(cam.a.class);

    public can(Supplier<bnf> $$0) {
        this.d = $$0;
    }

    public void a(int $$0, cam $$1) {
        this.c.add(new cca($$0, $$1));
    }

    @VisibleForTesting
    public void a(Predicate<cam> $$0) {
        this.c.removeIf($$1 -> $$0.test($$1.k()));
    }

    public void a(cam $$0) {
        for (cca $$12 : this.c) {
            if ($$12.k() != $$0 || !$$12.h()) continue;
            $$12.e();
        }
        this.c.removeIf($$1 -> $$1.k() == $$0);
    }

    private static boolean a(cca $$0, EnumSet<cam.a> $$1) {
        for (cam.a $$2 : $$0.j()) {
            if (!$$1.contains((Object)$$2)) continue;
            return true;
        }
        return false;
    }

    private static boolean a(cca $$0, Map<cam.a, cca> $$1) {
        for (cam.a $$2 : $$0.j()) {
            if ($$1.getOrDefault((Object)$$2, a).a($$0)) continue;
            return false;
        }
        return true;
    }

    public void a() {
        bnf $$02 = this.d.get();
        $$02.a("goalCleanup");
        for (cca $$1 : this.c) {
            if (!$$1.h() || !can.a($$1, this.e) && $$1.c()) continue;
            $$1.e();
        }
        this.b.entrySet().removeIf($$0 -> !((cca)$$0.getValue()).h());
        $$02.c();
        $$02.a("goalUpdate");
        for (cca $$2 : this.c) {
            if ($$2.h() || can.a($$2, this.e) || !can.a($$2, this.b) || !$$2.b()) continue;
            for (cam.a $$3 : $$2.j()) {
                cca $$4 = this.b.getOrDefault((Object)$$3, a);
                $$4.e();
                this.b.put($$3, $$2);
            }
            $$2.d();
        }
        $$02.c();
        this.a(true);
    }

    public void a(boolean $$0) {
        bnf $$1 = this.d.get();
        $$1.a("goalTick");
        for (cca $$2 : this.c) {
            if (!$$2.h() || !$$0 && !$$2.V_()) continue;
            $$2.a();
        }
        $$1.c();
    }

    public Set<cca> b() {
        return this.c;
    }

    public void a(cam.a $$0) {
        this.e.add($$0);
    }

    public void b(cam.a $$0) {
        this.e.remove((Object)$$0);
    }

    public void a(cam.a $$0, boolean $$1) {
        if ($$1) {
            this.b($$0);
        } else {
            this.a($$0);
        }
    }
}

