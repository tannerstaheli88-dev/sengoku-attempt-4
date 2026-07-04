/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

public interface fjf {
    public static final fjf a = new fjf(){

        @Override
        public void a(fhz $$0, int $$1, int $$2) {
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4) {
        }

        @Override
        public void b(fhz $$0, int $$1, int $$2, int $$3, int $$4) {
        }

        @Override
        public int c(fhz $$0, int $$1, int $$2, int $$3, int $$4) {
            return $$2;
        }

        @Override
        public int a() {
            return 0;
        }

        @Override
        public int b() {
            return 0;
        }
    };

    public static fjf a(fhx $$0, wz ... $$1) {
        return fjf.a($$0, Integer.MAX_VALUE, Integer.MAX_VALUE, $$1);
    }

    public static fjf a(fhx $$0, int $$1, wz ... $$2) {
        return fjf.a($$0, $$1, Integer.MAX_VALUE, $$2);
    }

    public static fjf a(fhx $$0, wz $$1, int $$2) {
        return fjf.a($$0, $$2, Integer.MAX_VALUE, $$1);
    }

    public static fjf a(final fhx $$0, final int $$1, final int $$2, final wz ... $$3) {
        if ($$3.length == 0) {
            return a;
        }
        return new fjf(){
            @Nullable
            private List<a> f;
            @Nullable
            private tw g;

            @Override
            public void a(fhz $$02, int $$12, int $$22) {
                this.a($$02, $$12, $$22, $$0.b, -1);
            }

            @Override
            public void a(fhz $$02, int $$12, int $$22, int $$32, int $$4) {
                int $$5 = $$22;
                for (a $$6 : this.c()) {
                    $$02.a($$0, $$6.a, $$12, $$5, $$4);
                    $$5 += $$32;
                }
            }

            @Override
            public void b(fhz $$02, int $$12, int $$22, int $$32, int $$4) {
                int $$5 = $$22;
                for (a $$6 : this.c()) {
                    $$02.b($$0, $$6.a, $$12, $$5, $$4);
                    $$5 += $$32;
                }
            }

            @Override
            public int c(fhz $$02, int $$12, int $$22, int $$32, int $$4) {
                int $$5 = $$22;
                for (a $$6 : this.c()) {
                    $$02.a($$0, $$6.a, $$12, $$5, $$4, false);
                    $$5 += $$32;
                }
                return $$5;
            }

            private List<a> c() {
                tw $$02 = tw.a();
                if (this.f != null && $$02 == this.g) {
                    return this.f;
                }
                this.g = $$02;
                ArrayList<aya> $$12 = new ArrayList<aya>();
                for (wz $$22 : $$3) {
                    $$12.addAll($$0.c($$22, $$1));
                }
                this.f = new ArrayList<a>();
                for (aya $$32 : $$12.subList(0, Math.min($$12.size(), $$2))) {
                    this.f.add(new a($$32, $$0.a($$32)));
                }
                return this.f;
            }

            @Override
            public int a() {
                return this.c().size();
            }

            @Override
            public int b() {
                return Math.min($$1, this.c().stream().mapToInt(a::b).max().orElse(0));
            }
        };
    }

    public void a(fhz var1, int var2, int var3);

    public void a(fhz var1, int var2, int var3, int var4, int var5);

    public void b(fhz var1, int var2, int var3, int var4, int var5);

    public int c(fhz var1, int var2, int var3, int var4, int var5);

    public int a();

    public int b();

    public static final class a
    extends Record {
        final aya a;
        private final int b;

        public a(aya $$0, int $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "text;width", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "text;width", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "text;width", "a", "b"}, this, $$0);
        }

        public aya a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }
}

