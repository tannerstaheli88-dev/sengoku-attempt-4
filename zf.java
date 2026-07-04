/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.annotation.Nullable;

public interface zf {
    public static final int a = 4096;

    public static <T extends wf, P extends ze<? super T>> zf a(final zi<P> $$0, final Function<Iterable<zg<? super T>>, P> $$1, final zd<? super T> $$2) {
        return new zf(){

            @Override
            public void a(zg<?> $$02, Consumer<zg<?>> $$12) {
                if ($$02.a() == $$0) {
                    ze $$22 = (ze)$$02;
                    $$12.accept($$2);
                    $$22.b().forEach($$12);
                    $$12.accept($$2);
                } else {
                    $$12.accept($$02);
                }
            }

            @Override
            @Nullable
            public a a(zg<?> $$02) {
                if ($$02 == $$2) {
                    return new a(){
                        private final List<zg<? super T>> b = new ArrayList();

                        @Override
                        @Nullable
                        public zg<?> a(zg<?> $$0) {
                            if ($$0 == $$2) {
                                return (zg)$$1.apply(this.b);
                            }
                            zg<?> $$1 = $$0;
                            if (this.b.size() >= 4096) {
                                throw new IllegalStateException("Too many packets in a bundle");
                            }
                            this.b.add($$1);
                            return null;
                        }
                    };
                }
                return null;
            }
        };
    }

    public void a(zg<?> var1, Consumer<zg<?>> var2);

    @Nullable
    public a a(zg<?> var1);

    public static interface a {
        @Nullable
        public zg<?> a(zg<?> var1);
    }
}

