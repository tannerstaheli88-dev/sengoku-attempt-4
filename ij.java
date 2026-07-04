/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  it.unimi.dsi.fastutil.ints.IntList
 *  it.unimi.dsi.fastutil.ints.IntLists
 *  it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntLists;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;

public class ij<T extends ev<T>>
implements ig<T> {
    private static final DecimalFormat a = ad.a(new DecimalFormat("#"), (? super T $$0) -> {
        $$0.setMaximumFractionDigits(15);
        $$0.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.US));
    });
    private static final int b = 8;
    private final List<String> c;
    private final Object2ObjectLinkedOpenHashMap<List<String>, ii<T>> d = new Object2ObjectLinkedOpenHashMap(8, 0.25f);
    private final akr e;
    private final List<a<T>> f;

    public ij(akr $$0, List<a<T>> $$1, List<String> $$2) {
        this.e = $$0;
        this.f = $$1;
        this.c = $$2;
    }

    @Override
    public akr a() {
        return this.e;
    }

    @Override
    public ii<T> a(@Nullable ub $$0, CommandDispatcher<T> $$1) throws ew {
        if ($$0 == null) {
            throw new ew(wz.a("commands.function.error.missing_arguments", wz.a(this.a())));
        }
        ArrayList<String> $$2 = new ArrayList<String>(this.c.size());
        for (String $$3 : this.c) {
            uy $$4 = $$0.c($$3);
            if ($$4 == null) {
                throw new ew(wz.a("commands.function.error.missing_argument", wz.a(this.a()), $$3));
            }
            $$2.add(ij.a($$4));
        }
        ii $$5 = (ii)this.d.getAndMoveToLast($$2);
        if ($$5 != null) {
            return $$5;
        }
        if (this.d.size() >= 8) {
            this.d.removeFirst();
        }
        ii<T> $$6 = this.a(this.c, $$2, $$1);
        this.d.put($$2, $$6);
        return $$6;
    }

    private static String a(uy $$0) {
        if ($$0 instanceof ue) {
            ue $$1 = (ue)$$0;
            return a.format($$1.k());
        }
        if ($$0 instanceof uc) {
            uc $$2 = (uc)$$0;
            return a.format($$2.j());
        }
        if ($$0 instanceof tz) {
            tz $$3 = (tz)$$0;
            return String.valueOf($$3.i());
        }
        if ($$0 instanceof ut) {
            ut $$4 = (ut)$$0;
            return String.valueOf($$4.h());
        }
        if ($$0 instanceof uj) {
            uj $$5 = (uj)$$0;
            return String.valueOf($$5.f());
        }
        return $$0.s_();
    }

    private static void a(List<String> $$0, IntList $$1, List<String> $$22) {
        $$22.clear();
        $$1.forEach($$2 -> $$22.add((String)$$0.get($$2)));
    }

    private ii<T> a(List<String> $$0, List<String> $$12, CommandDispatcher<T> $$2) throws ew {
        ArrayList $$3 = new ArrayList(this.f.size());
        ArrayList<String> $$4 = new ArrayList<String>($$12.size());
        for (a<T> $$5 : this.f) {
            ij.a($$12, $$5.a(), $$4);
            $$3.add($$5.a($$4, $$2, this.e));
        }
        return new ik(this.a().a($$1 -> $$1 + "/" + $$0.hashCode()), $$3);
    }

    static interface a<T> {
        public IntList a();

        public hw<T> a(List<String> var1, CommandDispatcher<T> var2, akr var3) throws ew;
    }

    static class b<T extends ev<T>>
    implements a<T> {
        private final il a;
        private final IntList b;
        private final T c;

        public b(il $$0, IntList $$1, T $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        public IntList a() {
            return this.b;
        }

        @Override
        public hw<T> a(List<String> $$0, CommandDispatcher<T> $$1, akr $$2) throws ew {
            String $$3 = this.a.a($$0);
            try {
                return ig.a($$1, this.c, new StringReader($$3));
            }
            catch (CommandSyntaxException $$4) {
                throw new ew(wz.a("commands.function.error.parse", wz.a($$2), $$3, $$4.getMessage()));
            }
        }
    }

    static class c<T>
    implements a<T> {
        private final hw<T> a;

        public c(hw<T> $$0) {
            this.a = $$0;
        }

        @Override
        public IntList a() {
            return IntLists.emptyList();
        }

        @Override
        public hw<T> a(List<String> $$0, CommandDispatcher<T> $$1, akr $$2) {
            return this.a;
        }
    }
}

