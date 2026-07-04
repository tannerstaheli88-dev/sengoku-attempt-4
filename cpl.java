/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.HashCommon
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.HashCommon;
import java.util.Arrays;
import java.util.Collection;
import javax.annotation.Nullable;

public final class cpl {
    private static final cpl b = new cpl(null, 0L);
    public static final int a = 64;
    @Nullable
    private final cpm c;
    private final long d;

    private cpl(@Nullable cpm $$0, long $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    static cpl a(cpm $$0, Collection<cpj> $$1) {
        if ($$1.isEmpty()) {
            return b;
        }
        long $$2 = cpl.a($$0, 0L, $$1);
        return new cpl($$0, $$2);
    }

    public static cpl a() {
        return b;
    }

    public static cpl a(cpj $$0) {
        return new cpl($$0.a, $$0.b);
    }

    public static cpl a(cpj $$0, cpj ... $$1) {
        long $$2 = $$1.length == 0 ? $$0.b : cpl.a($$0.a, $$0.b, Arrays.asList($$1));
        return new cpl($$0.a, $$2);
    }

    private static long a(cpm $$0, long $$1, Iterable<cpj> $$2) {
        for (cpj $$3 : $$2) {
            if ($$0 != $$3.a) {
                throw new IllegalStateException("Mismatched feature universe, expected '" + String.valueOf($$0) + "', but got '" + String.valueOf($$3.a) + "'");
            }
            $$1 |= $$3.b;
        }
        return $$1;
    }

    public boolean b(cpj $$0) {
        if (this.c != $$0.a) {
            return false;
        }
        return (this.d & $$0.b) != 0L;
    }

    public boolean b() {
        return this.equals(b);
    }

    public boolean a(cpl $$0) {
        if (this.c == null) {
            return true;
        }
        if (this.c != $$0.c) {
            return false;
        }
        return (this.d & ($$0.d ^ 0xFFFFFFFFFFFFFFFFL)) == 0L;
    }

    public boolean b(cpl $$0) {
        if (this.c == null || $$0.c == null || this.c != $$0.c) {
            return false;
        }
        return (this.d & $$0.d) != 0L;
    }

    public cpl c(cpl $$0) {
        if (this.c == null) {
            return $$0;
        }
        if ($$0.c == null) {
            return this;
        }
        if (this.c != $$0.c) {
            throw new IllegalArgumentException("Mismatched set elements: '" + String.valueOf(this.c) + "' != '" + String.valueOf($$0.c) + "'");
        }
        return new cpl(this.c, this.d | $$0.d);
    }

    public cpl d(cpl $$0) {
        if (this.c == null || $$0.c == null) {
            return this;
        }
        if (this.c != $$0.c) {
            throw new IllegalArgumentException("Mismatched set elements: '" + String.valueOf(this.c) + "' != '" + String.valueOf($$0.c) + "'");
        }
        long $$1 = this.d & ($$0.d ^ 0xFFFFFFFFFFFFFFFFL);
        if ($$1 == 0L) {
            return b;
        }
        return new cpl(this.c, $$1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof cpl)) return false;
        cpl $$1 = (cpl)$$0;
        if (this.c != $$1.c) return false;
        if (this.d != $$1.d) return false;
        return true;
    }

    public int hashCode() {
        return (int)HashCommon.mix((long)this.d);
    }
}

