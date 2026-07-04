/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class hi {
    public static final int a = Integer.MAX_VALUE;
    public static final BiConsumer<exc, List<? extends bsr>> b = ($$0, $$1) -> {};
    private static final dxn<bsr, ?> c = new dxn<bsr, bsr>(){

        @Override
        public bsr a(bsr $$0) {
            return $$0;
        }

        @Override
        public Class<? extends bsr> a() {
            return bsr.class;
        }
    };
    private final int d;
    private final boolean e;
    private final boolean f;
    private final List<Predicate<bsr>> g;
    private final dh.c h;
    private final Function<exc, exc> i;
    @Nullable
    private final ewx j;
    private final BiConsumer<exc, List<? extends bsr>> k;
    private final boolean l;
    @Nullable
    private final String m;
    @Nullable
    private final UUID n;
    private final dxn<bsr, ?> o;
    private final boolean p;

    public hi(int $$0, boolean $$1, boolean $$2, List<Predicate<bsr>> $$3, dh.c $$4, Function<exc, exc> $$5, @Nullable ewx $$6, BiConsumer<exc, List<? extends bsr>> $$7, boolean $$8, @Nullable String $$9, @Nullable UUID $$10, @Nullable bsx<?> $$11, boolean $$12) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
        this.i = $$5;
        this.j = $$6;
        this.k = $$7;
        this.l = $$8;
        this.m = $$9;
        this.n = $$10;
        this.o = $$11 == null ? c : $$11;
        this.p = $$12;
    }

    public int a() {
        return this.d;
    }

    public boolean b() {
        return this.e;
    }

    public boolean c() {
        return this.l;
    }

    public boolean d() {
        return this.f;
    }

    public boolean e() {
        return this.p;
    }

    private void e(et $$0) throws CommandSyntaxException {
        if (this.p && !$$0.c(2)) {
            throw fg.f.create();
        }
    }

    public bsr a(et $$0) throws CommandSyntaxException {
        this.e($$0);
        List<? extends bsr> $$1 = this.b($$0);
        if ($$1.isEmpty()) {
            throw fg.d.create();
        }
        if ($$1.size() > 1) {
            throw fg.a.create();
        }
        return $$1.get(0);
    }

    public List<? extends bsr> b(et $$0) throws CommandSyntaxException {
        this.e($$0);
        if (!this.e) {
            return this.d($$0);
        }
        if (this.m != null) {
            aqv $$1 = $$0.l().ah().a(this.m);
            if ($$1 == null) {
                return List.of();
            }
            return List.of($$1);
        }
        if (this.n != null) {
            for (aqu $$2 : $$0.l().K()) {
                bsr $$3 = $$2.a(this.n);
                if ($$3 == null) continue;
                if (!$$3.am().a($$0.w())) break;
                return List.of($$3);
            }
            return List.of();
        }
        exc $$4 = this.i.apply($$0.d());
        ewx $$5 = this.a($$4);
        if (this.l) {
            Predicate<bsr> $$6 = this.a($$4, $$5, null);
            if ($$0.f() != null && $$6.test($$0.f())) {
                return List.of($$0.f());
            }
            return List.of();
        }
        Predicate<bsr> $$7 = this.a($$4, $$5, $$0.w());
        ObjectArrayList $$8 = new ObjectArrayList();
        if (this.d()) {
            this.a((List<bsr>)$$8, $$0.e(), $$5, $$7);
        } else {
            for (aqu $$9 : $$0.l().K()) {
                this.a((List<bsr>)$$8, $$9, $$5, $$7);
            }
        }
        return this.a($$4, (List)$$8);
    }

    private void a(List<bsr> $$0, aqu $$1, @Nullable ewx $$2, Predicate<bsr> $$3) {
        int $$4 = this.f();
        if ($$0.size() >= $$4) {
            return;
        }
        if ($$2 != null) {
            $$1.a(this.o, $$2, $$3, $$0, $$4);
        } else {
            $$1.a(this.o, $$3, $$0, $$4);
        }
    }

    private int f() {
        return this.k == b ? this.d : Integer.MAX_VALUE;
    }

    public aqv c(et $$0) throws CommandSyntaxException {
        this.e($$0);
        List<aqv> $$1 = this.d($$0);
        if ($$1.size() != 1) {
            throw fg.e.create();
        }
        return $$1.get(0);
    }

    public List<aqv> d(et $$0) throws CommandSyntaxException {
        ObjectArrayList $$9;
        this.e($$0);
        if (this.m != null) {
            aqv $$1 = $$0.l().ah().a(this.m);
            if ($$1 == null) {
                return List.of();
            }
            return List.of($$1);
        }
        if (this.n != null) {
            aqv $$2 = $$0.l().ah().a(this.n);
            if ($$2 == null) {
                return List.of();
            }
            return List.of($$2);
        }
        exc $$3 = this.i.apply($$0.d());
        ewx $$4 = this.a($$3);
        Predicate<bsr> $$5 = this.a($$3, $$4, null);
        if (this.l) {
            aqv $$6;
            bsr bsr2 = $$0.f();
            if (bsr2 instanceof aqv && $$5.test($$6 = (aqv)bsr2)) {
                return List.of($$6);
            }
            return List.of();
        }
        int $$7 = this.f();
        if (this.d()) {
            List<aqv> $$8 = $$0.e().a($$5, $$7);
        } else {
            $$9 = new ObjectArrayList();
            for (aqv $$10 : $$0.l().ah().t()) {
                if (!$$5.test($$10)) continue;
                $$9.add($$10);
                if ($$9.size() < $$7) continue;
                return $$9;
            }
        }
        return this.a($$3, (List)$$9);
    }

    @Nullable
    private ewx a(exc $$0) {
        return this.j != null ? this.j.c($$0) : null;
    }

    private Predicate<bsr> a(exc $$0, @Nullable ewx $$12, @Nullable cpl $$2) {
        ObjectArrayList $$9;
        boolean $$5;
        boolean $$4;
        boolean $$3 = $$2 != null;
        int $$6 = ($$3 ? 1 : 0) + (($$4 = $$12 != null) ? 1 : 0) + (($$5 = !this.h.c()) ? 1 : 0);
        if ($$6 == 0) {
            List<Predicate<bsr>> $$7 = this.g;
        } else {
            ObjectArrayList $$8 = new ObjectArrayList(this.g.size() + $$6);
            $$8.addAll(this.g);
            if ($$3) {
                $$8.add($$1 -> $$1.am().a($$2));
            }
            if ($$4) {
                $$8.add($$1 -> $$12.c($$1.cK()));
            }
            if ($$5) {
                $$8.add($$1 -> this.h.e($$1.g($$0)));
            }
            $$9 = $$8;
        }
        return ad.a($$9);
    }

    private <T extends bsr> List<T> a(exc $$0, List<T> $$1) {
        if ($$1.size() > 1) {
            this.k.accept($$0, $$1);
        }
        return $$1.subList(0, Math.min(this.d, $$1.size()));
    }

    public static wz a(List<? extends bsr> $$0) {
        return xc.b($$0, bsr::S_);
    }
}

