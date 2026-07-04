/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.function.Function;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class atm {
    private static final Logger a = LogUtils.getLogger();
    private final asp b;
    private final c c;
    private final a d;
    private final asr e;

    @Nullable
    public static atm a(asp $$0, c $$1, ass $$2, asr $$3) {
        int $$4 = ab.b().a($$2);
        a $$5 = atm.a($$0, $$1, $$4);
        return $$5 != null ? new atm($$0, $$1, $$5, $$3) : null;
    }

    public atm(asp $$0, c $$1, a $$2, asr $$3) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public static a a(asp $$0, c $$1, int $$2) {
        try (asq $$3 = $$1.a($$0);){
            atf $$4 = $$3.a(atf.b);
            if ($$4 == null) {
                a.warn("Missing metadata in pack {}", (Object)$$0.a());
                a a2 = null;
                return a2;
            }
            asm $$5 = $$3.a(asm.a);
            cpl $$6 = $$5 != null ? $$5.a() : cpl.a();
            ayg<Integer> $$7 = atm.a($$0.a(), $$4);
            atn $$8 = atn.a($$7, $$2);
            aso $$9 = $$3.a(aso.a);
            List<String> $$10 = $$9 != null ? $$9.a($$2) : List.of();
            a a3 = new a($$4.a(), $$8, $$6, $$10);
            return a3;
        }
        catch (Exception $$11) {
            a.warn("Failed to read pack {} metadata", (Object)$$0.a(), (Object)$$11);
            return null;
        }
    }

    private static ayg<Integer> a(String $$0, atf $$1) {
        int $$2 = $$1.b();
        if ($$1.c().isEmpty()) {
            return new ayg<Integer>($$2);
        }
        ayg<Integer> $$3 = $$1.c().get();
        if (!$$3.a($$2)) {
            a.warn("Pack {} declared support for versions {} but declared main format is {}, defaulting to {}", new Object[]{$$0, $$3, $$2, $$2});
            return new ayg<Integer>($$2);
        }
        return $$3;
    }

    public asp a() {
        return this.b;
    }

    public wz b() {
        return this.b.b();
    }

    public wz c() {
        return this.d.a();
    }

    public wz a(boolean $$0) {
        return this.b.a($$0, this.d.a);
    }

    public atn d() {
        return this.d.b();
    }

    public cpl e() {
        return this.d.c();
    }

    public asq f() {
        return this.c.a(this.b, this.d);
    }

    public String g() {
        return this.b.a();
    }

    public asr h() {
        return this.e;
    }

    public boolean i() {
        return this.e.a();
    }

    public boolean j() {
        return this.e.c();
    }

    public b k() {
        return this.e.b();
    }

    public atq l() {
        return this.b.c();
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof atm)) {
            return false;
        }
        atm $$1 = (atm)$$0;
        return this.b.equals($$1.b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public static interface c {
        public asq a(asp var1);

        public asq a(asp var1, a var2);
    }

    public static final class a
    extends Record {
        final wz a;
        private final atn b;
        private final cpl c;
        private final List<String> d;

        public a(wz $$0, atn $$1, cpl $$2, List<String> $$3) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "description;compatibility;requestedFeatures;overlays", "a", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "description;compatibility;requestedFeatures;overlays", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "description;compatibility;requestedFeatures;overlays", "a", "b", "c", "d"}, this, $$0);
        }

        public wz a() {
            return this.a;
        }

        public atn b() {
            return this.b;
        }

        public cpl c() {
            return this.c;
        }

        public List<String> d() {
            return this.d;
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b();
        public static final /* enum */ b b = new b();
        private static final /* synthetic */ b[] c;

        public static b[] values() {
            return (b[])c.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        public <T> int a(List<T> $$0, T $$1, Function<T, asr> $$2, boolean $$3) {
            asr $$8;
            int $$7;
            b $$4;
            b b2 = $$4 = $$3 ? this.a() : this;
            if ($$4 == b) {
                asr $$6;
                int $$5;
                for ($$5 = 0; $$5 < $$0.size() && ($$6 = $$2.apply($$0.get($$5))).c() && $$6.b() == this; ++$$5) {
                }
                $$0.add($$5, $$1);
                return $$5;
            }
            for ($$7 = $$0.size() - 1; $$7 >= 0 && ($$8 = $$2.apply($$0.get($$7))).c() && $$8.b() == this; --$$7) {
            }
            $$0.add($$7 + 1, $$1);
            return $$7 + 1;
        }

        public b a() {
            return this == a ? b : a;
        }

        private static /* synthetic */ b[] b() {
            return new b[]{a, b};
        }

        static {
            c = atm$b.b();
        }
    }
}

