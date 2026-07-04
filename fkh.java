/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  javax.annotation.Nullable
 *  org.joml.Vector2i
 */
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.joml.Vector2i;

public interface fkh
extends fki {
    public List<? extends fki> aK_();

    default public Optional<fki> b_(double $$0, double $$1) {
        for (fki fki2 : this.aK_()) {
            if (!fki2.c($$0, $$1)) continue;
            return Optional.of(fki2);
        }
        return Optional.empty();
    }

    @Override
    default public boolean a(double $$0, double $$1, int $$2) {
        for (fki fki2 : this.aK_()) {
            if (!fki2.a($$0, $$1, $$2)) continue;
            this.a(fki2);
            if ($$2 == 0) {
                this.b_(true);
            }
            return true;
        }
        return false;
    }

    @Override
    default public boolean b(double $$0, double $$1, int $$2) {
        if ($$2 == 0 && this.aM_()) {
            this.b_(false);
            if (this.aN_() != null) {
                return this.aN_().b($$0, $$1, $$2);
            }
        }
        return this.b_($$0, $$1).filter($$3 -> $$3.b($$0, $$1, $$2)).isPresent();
    }

    @Override
    default public boolean a(double $$0, double $$1, int $$2, double $$3, double $$4) {
        if (this.aN_() != null && this.aM_() && $$2 == 0) {
            return this.aN_().a($$0, $$1, $$2, $$3, $$4);
        }
        return false;
    }

    public boolean aM_();

    public void b_(boolean var1);

    @Override
    default public boolean a(double $$0, double $$1, double $$2, double $$3) {
        return this.b_($$0, $$1).filter($$4 -> $$4.a($$0, $$1, $$2, $$3)).isPresent();
    }

    @Override
    default public boolean a(int $$0, int $$1, int $$2) {
        return this.aN_() != null && this.aN_().a($$0, $$1, $$2);
    }

    @Override
    default public boolean c(int $$0, int $$1, int $$2) {
        return this.aN_() != null && this.aN_().c($$0, $$1, $$2);
    }

    @Override
    default public boolean a(char $$0, int $$1) {
        return this.aN_() != null && this.aN_().a($$0, $$1);
    }

    @Nullable
    public fki aN_();

    public void a(@Nullable fki var1);

    @Override
    default public void a(boolean $$0) {
    }

    @Override
    default public boolean aO_() {
        return this.aN_() != null;
    }

    @Override
    @Nullable
    default public fhw aP_() {
        fki $$0 = this.aN_();
        if ($$0 != null) {
            return fhw.a(this, $$0.aP_());
        }
        return null;
    }

    @Override
    @Nullable
    default public fhw a(fmo $$0) {
        fhw $$2;
        fki $$1 = this.aN_();
        if ($$1 != null && ($$2 = $$1.a($$0)) != null) {
            return fhw.a(this, $$2);
        }
        if ($$0 instanceof fmo.c) {
            fmo.c $$3 = (fmo.c)$$0;
            return this.a($$3);
        }
        if ($$0 instanceof fmo.a) {
            fmo.a $$4 = (fmo.a)$$0;
            return this.a($$4);
        }
        return null;
    }

    @Nullable
    private fhw a(fmo.c $$02) {
        Supplier<fki> $$10;
        BooleanSupplier $$9;
        int $$7;
        boolean $$1 = $$02.b();
        fki $$2 = this.aN_();
        ArrayList<? extends fki> $$3 = new ArrayList<fki>(this.aK_());
        Collections.sort($$3, Comparator.comparingInt($$0 -> $$0.I()));
        int $$4 = $$3.indexOf($$2);
        if ($$2 != null && $$4 >= 0) {
            int $$5 = $$4 + ($$1 ? 1 : 0);
        } else if ($$1) {
            boolean $$6 = false;
        } else {
            $$7 = $$3.size();
        }
        ListIterator $$8 = $$3.listIterator($$7);
        BooleanSupplier booleanSupplier = $$1 ? $$8::hasNext : ($$9 = $$8::hasPrevious);
        Supplier<fki> supplier = $$1 ? $$8::next : ($$10 = $$8::previous);
        while ($$9.getAsBoolean()) {
            fki $$11 = $$10.get();
            fhw $$12 = $$11.a($$02);
            if ($$12 == null) continue;
            return fhw.a(this, $$12);
        }
        return null;
    }

    @Nullable
    private fhw a(fmo.a $$0) {
        fki $$1 = this.aN_();
        if ($$1 == null) {
            fmq $$2 = $$0.b();
            fms $$3 = this.H().c($$2.b());
            return fhw.a(this, this.a($$3, $$2, null, $$0));
        }
        fms $$4 = $$1.H();
        return fhw.a(this, this.a($$4, $$0.b(), $$1, $$0));
    }

    @Nullable
    private fhw a(fms $$0, fmq $$12, @Nullable fki $$2, fmo $$3) {
        fmp $$4 = $$12.a();
        fmp $$5 = $$4.a();
        fmq $$6 = $$5.b();
        int $$7 = $$0.b($$12.b());
        ArrayList<fki> $$8 = new ArrayList<fki>();
        for (fki fki2 : this.aK_()) {
            fms $$10;
            if (fki2 == $$2 || !($$10 = fki2.H()).a($$0, $$5)) continue;
            int $$11 = $$10.b($$12.b());
            if ($$12.a($$11, $$7)) {
                $$8.add(fki2);
                continue;
            }
            if ($$11 != $$7 || !$$12.a($$10.b($$12), $$0.b($$12))) continue;
            $$8.add(fki2);
        }
        Comparator<fki> $$122 = Comparator.comparing($$1 -> $$1.H().b($$12.b()), $$12.d());
        Comparator<fki> comparator = Comparator.comparing($$1 -> $$1.H().b($$6.b()), $$6.d());
        $$8.sort($$122.thenComparing(comparator));
        for (fki $$14 : $$8) {
            fhw $$15 = $$14.a($$3);
            if ($$15 == null) continue;
            return $$15;
        }
        return this.b($$0, $$12, $$2, $$3);
    }

    @Nullable
    private fhw b(fms $$0, fmq $$1, @Nullable fki $$2, fmo $$3) {
        fmp $$4 = $$1.a();
        fmp $$5 = $$4.a();
        ArrayList<Pair> $$6 = new ArrayList<Pair>();
        fmr $$7 = fmr.a($$4, $$0.b($$1), $$0.b($$5));
        for (fki fki2 : this.aK_()) {
            fms $$9;
            fmr $$10;
            if (fki2 == $$2 || !$$1.a(($$10 = fmr.a($$4, ($$9 = fki2.H()).b($$1.b()), $$9.b($$5))).a($$4), $$7.a($$4))) continue;
            long $$11 = Vector2i.distanceSquared((int)$$7.a(), (int)$$7.b(), (int)$$10.a(), (int)$$10.b());
            $$6.add(Pair.of((Object)fki2, (Object)$$11));
        }
        $$6.sort(Comparator.comparingDouble(Pair::getSecond));
        for (Pair pair : $$6) {
            fhw $$13 = ((fki)pair.getFirst()).a($$3);
            if ($$13 == null) continue;
            return $$13;
        }
        return null;
    }
}

