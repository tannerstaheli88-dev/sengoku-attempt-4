/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;

public record tr(String a, String b, String c, dmm d, int e, long f, boolean g, boolean h, int i, int j, boolean k, Consumer<sw> l) {
    private final String a;
    private final String b;
    private final String c;
    private final dmm d;
    private final int e;
    private final long f;
    private final boolean g;
    private final boolean h;
    private final int i;
    private final int j;
    private final boolean k;
    private final Consumer<sw> l;

    public tr(String $$0, String $$1, String $$2, int $$3, long $$4, boolean $$5, Consumer<sw> $$6) {
        this($$0, $$1, $$2, dmm.a, $$3, $$4, $$5, false, 1, 1, false, $$6);
    }

    public tr(String $$0, String $$1, String $$2, dmm $$3, int $$4, long $$5, boolean $$6, Consumer<sw> $$7) {
        this($$0, $$1, $$2, $$3, $$4, $$5, $$6, false, 1, 1, false, $$7);
    }

    public void a(sw $$0) {
        this.l.accept($$0);
    }

    @Override
    public String toString() {
        return this.b;
    }

    public boolean a() {
        return this.i > 1;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tr.class, "batchName;testName;structureName;rotation;maxTicks;setupTicks;required;manualOnly;maxAttempts;requiredSuccesses;skyAccess;function", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tr.class, "batchName;testName;structureName;rotation;maxTicks;setupTicks;required;manualOnly;maxAttempts;requiredSuccesses;skyAccess;function", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l"}, this, $$0);
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public dmm e() {
        return this.d;
    }

    public int f() {
        return this.e;
    }

    public long g() {
        return this.f;
    }

    public boolean h() {
        return this.g;
    }

    public boolean i() {
        return this.h;
    }

    public int j() {
        return this.i;
    }

    public int k() {
        return this.j;
    }

    public boolean l() {
        return this.k;
    }

    public Consumer<sw> m() {
        return this.l;
    }
}

