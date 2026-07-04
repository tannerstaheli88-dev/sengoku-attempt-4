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
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class eqg
implements eqi {
    private static final Logger b = LogUtils.getLogger();
    private final dcw c;
    private final int d;
    private final ArrayDeque<c> e = new ArrayDeque();
    private final List<c> f = new ArrayList<c>();
    private int g = 0;

    public eqg(dcw $$0, int $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public void a(ji $$0, dtc $$1, jd $$2, jd $$3, int $$4, int $$5) {
        this.a($$2, new d($$0, $$1, $$2.j(), $$3.j(), $$4, $$5));
    }

    @Override
    public void a(jd $$0, dfy $$1, jd $$2) {
        this.a($$0, new e($$0, $$1, $$2.j()));
    }

    @Override
    public void a(dtc $$0, jd $$1, dfy $$2, jd $$3, boolean $$4) {
        this.a($$1, new a($$0, $$1.j(), $$2, $$3.j(), $$4));
    }

    @Override
    public void a(jd $$0, dfy $$1, @Nullable ji $$2) {
        this.a($$0, new b($$0.j(), $$1, $$2));
    }

    private void a(jd $$0, c $$1) {
        boolean $$2 = this.g > 0;
        boolean $$3 = this.d >= 0 && this.g >= this.d;
        ++this.g;
        if (!$$3) {
            if ($$2) {
                this.f.add($$1);
            } else {
                this.e.push($$1);
            }
        } else if (this.g - 1 == this.d) {
            b.error("Too many chained neighbor updates. Skipping the rest. First skipped position: " + $$0.x());
        }
        if (!$$2) {
            this.a();
        }
    }

    private void a() {
        try {
            block3: while (!this.e.isEmpty() || !this.f.isEmpty()) {
                for (int $$0 = this.f.size() - 1; $$0 >= 0; --$$0) {
                    this.e.push(this.f.get($$0));
                }
                this.f.clear();
                c $$1 = this.e.peek();
                while (this.f.isEmpty()) {
                    if ($$1.a(this.c)) continue;
                    this.e.pop();
                    continue block3;
                }
            }
        }
        finally {
            this.e.clear();
            this.f.clear();
            this.g = 0;
        }
    }

    record d(ji a, dtc b, jd c, jd d, int e, int f) implements c
    {
        @Override
        public boolean a(dcw $$0) {
            eqi.a($$0, this.a, this.b, this.c, this.d, this.e, this.f);
            return false;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "direction;state;pos;neighborPos;updateFlags;updateLimit", "a", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "direction;state;pos;neighborPos;updateFlags;updateLimit", "a", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "direction;state;pos;neighborPos;updateFlags;updateLimit", "a", "b", "c", "d", "e", "f"}, this, $$0);
        }
    }

    static interface c {
        public boolean a(dcw var1);
    }

    record e(jd a, dfy b, jd c) implements c
    {
        @Override
        public boolean a(dcw $$0) {
            dtc $$1 = $$0.a_(this.a);
            eqi.a($$0, $$1, this.a, this.b, this.c, false);
            return false;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "pos;block;neighborPos", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "pos;block;neighborPos", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "pos;block;neighborPos", "a", "b", "c"}, this, $$0);
        }
    }

    record a(dtc a, jd b, dfy c, jd d, boolean e) implements c
    {
        @Override
        public boolean a(dcw $$0) {
            eqi.a($$0, this.a, this.b, this.c, this.d, this.e);
            return false;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "state;pos;block;neighborPos;movedByPiston", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "state;pos;block;neighborPos;movedByPiston", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "state;pos;block;neighborPos;movedByPiston", "a", "b", "c", "d", "e"}, this, $$0);
        }
    }

    static final class b
    implements c {
        private final jd a;
        private final dfy b;
        @Nullable
        private final ji c;
        private int d = 0;

        b(jd $$0, dfy $$1, @Nullable ji $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            if (eqi.a[this.d] == $$2) {
                ++this.d;
            }
        }

        @Override
        public boolean a(dcw $$0) {
            jd $$1 = this.a.a(eqi.a[this.d++]);
            dtc $$2 = $$0.a_($$1);
            eqi.a($$0, $$2, $$1, this.b, this.a, false);
            if (this.d < eqi.a.length && eqi.a[this.d] == this.c) {
                ++this.d;
            }
            return this.d < eqi.a.length;
        }
    }
}

