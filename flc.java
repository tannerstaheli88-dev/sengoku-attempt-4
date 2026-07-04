/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class flc
extends Enum<flc>
implements azk {
    public static final /* enum */ flc a = new flc("uniform");
    public static final /* enum */ flc b = new flc("jp");
    public static final Codec<flc> c;
    private final String d;
    private static final /* synthetic */ flc[] e;

    public static flc[] values() {
        return (flc[])e.clone();
    }

    public static flc valueOf(String $$0) {
        return Enum.valueOf(flc.class, $$0);
    }

    private flc(String $$0) {
        this.d = $$0;
    }

    @Override
    public String c() {
        return this.d;
    }

    private static /* synthetic */ flc[] a() {
        return new flc[]{a, b};
    }

    static {
        e = flc.a();
        c = azk.a(flc::values);
    }

    public static class a {
        private final Map<flc, Boolean> c;
        public static final Codec<a> a = Codec.unboundedMap(c, (Codec)Codec.BOOL).xmap(a::new, $$0 -> $$0.c);
        public static final a b = new a(Map.of());

        public a(Map<flc, Boolean> $$0) {
            this.c = $$0;
        }

        public boolean a(Set<flc> $$0) {
            for (Map.Entry<flc, Boolean> $$1 : this.c.entrySet()) {
                if ($$0.contains($$1.getKey()) == $$1.getValue().booleanValue()) continue;
                return false;
            }
            return true;
        }

        public a a(a $$0) {
            HashMap<flc, Boolean> $$1 = new HashMap<flc, Boolean>($$0.c);
            $$1.putAll(this.c);
            return new a(Map.copyOf($$1));
        }
    }
}

