/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public class bst {
    private final Map<bss, List<exc>> a;

    bst(Map<bss, List<exc>> $$0) {
        this.a = $$0;
    }

    public static bst a(float $$0, float $$1) {
        return bst.a().a($$0, $$1);
    }

    public static a a() {
        return new a();
    }

    public bst a(float $$0, float $$1, float $$2) {
        EnumMap<bss, List<exc>> $$3 = new EnumMap<bss, List<exc>>(bss.class);
        for (Map.Entry<bss, List<exc>> $$4 : this.a.entrySet()) {
            $$3.put($$4.getKey(), bst.a($$4.getValue(), $$0, $$1, $$2));
        }
        return new bst($$3);
    }

    private static List<exc> a(List<exc> $$0, float $$1, float $$2, float $$3) {
        ArrayList<exc> $$4 = new ArrayList<exc>($$0.size());
        for (exc $$5 : $$0) {
            $$4.add($$5.d($$1, $$2, $$3));
        }
        return $$4;
    }

    @Nullable
    public exc a(bss $$0, int $$1, float $$2) {
        List<exc> $$3 = this.a.get((Object)$$0);
        if ($$1 < 0 || $$1 >= $$3.size()) {
            return null;
        }
        return bst.a($$3.get($$1), $$2);
    }

    public exc b(bss $$0, int $$1, float $$2) {
        exc $$3 = this.a($$0, $$1, $$2);
        if ($$3 == null) {
            throw new IllegalStateException("Had no attachment point of type: " + String.valueOf((Object)$$0) + " for index: " + $$1);
        }
        return $$3;
    }

    public exc c(bss $$0, int $$1, float $$2) {
        List<exc> $$3 = this.a.get((Object)$$0);
        if ($$3.isEmpty()) {
            throw new IllegalStateException("Had no attachment points of type: " + String.valueOf((Object)$$0));
        }
        exc $$4 = $$3.get(ayo.a($$1, 0, $$3.size() - 1));
        return bst.a($$4, $$2);
    }

    private static exc a(exc $$0, float $$1) {
        return $$0.b(-$$1 * ((float)Math.PI / 180));
    }

    public static class a {
        private final Map<bss, List<exc>> a = new EnumMap<bss, List<exc>>(bss.class);

        a() {
        }

        public a a(bss $$0, float $$1, float $$2, float $$3) {
            return this.a($$0, new exc($$1, $$2, $$3));
        }

        public a a(bss $$02, exc $$1) {
            this.a.computeIfAbsent($$02, $$0 -> new ArrayList(1)).add($$1);
            return this;
        }

        public bst a(float $$0, float $$1) {
            EnumMap<bss, List<exc>> $$2 = new EnumMap<bss, List<exc>>(bss.class);
            bss[] bssArray = bss.values();
            int n2 = bssArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                bss $$3;
                List<exc> $$4 = this.a.get((Object)($$3 = bssArray[i2]));
                $$2.put($$3, $$4 != null ? List.copyOf($$4) : $$3.a($$0, $$1));
            }
            return new bst($$2);
        }
    }
}

