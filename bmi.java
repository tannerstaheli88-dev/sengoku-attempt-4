/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public interface bmi<S> {
    public void a(int var1, bmn<S> var2, Object var3);

    default public void a(int $$0, Object $$1) {
        this.a($$0, bmn.b(), $$1);
    }

    public void a(int var1);

    public static class a<S>
    implements bmi<S> {
        private final List<bmj<S>> a = new ArrayList<bmj<S>>();
        private int b = -1;

        private void b(int $$0) {
            if ($$0 > this.b) {
                this.b = $$0;
                this.a.clear();
            }
        }

        @Override
        public void a(int $$0) {
            this.b($$0);
        }

        @Override
        public void a(int $$0, bmn<S> $$1, Object $$2) {
            this.b($$0);
            if ($$0 == this.b) {
                this.a.add(new bmj<S>($$0, $$1, $$2));
            }
        }

        public List<bmj<S>> a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }
}

