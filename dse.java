/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Predicate;

public interface dse {
    public static final dse a = ($$0, $$1, $$22, $$32, $$4) -> $$1.a($$0, $$2 -> $$2.do().a($$22, $$32) && !$$2.f() && !$$2.R_()).stream().filter($$3 -> !$$4 || dse.a($$0, $$22.b(), $$3.by())).map(bsr::cz).toList();
    public static final dse b = ($$0, $$1, $$22, $$32, $$4) -> $$1.a($$0, $$2 -> $$2.do().a($$22, $$32) && !$$2.R_()).stream().filter($$3 -> !$$4 || dse.a($$0, $$22.b(), $$3.by())).map(bsr::cz).toList();
    public static final dse c = ($$0, $$1, $$2, $$32, $$4) -> {
        ewx $$5 = new ewx($$2).g($$32);
        return $$1.a($$0, bsx.aJ, $$5, btn::bE).stream().filter($$3 -> !$$4 || dse.a($$0, $$2.b(), $$3.by())).map(bsr::cz).toList();
    };

    public List<UUID> detect(aqu var1, a var2, jd var3, double var4, boolean var6);

    private static boolean a(dcw $$0, exc $$1, exc $$2) {
        ewy $$3 = $$0.a(new dcf($$2, $$1, dcf.a.c, dcf.b.a, exh.a()));
        return $$3.a().equals(jd.a($$1)) || $$3.c() == exa.a.a;
    }

    public static interface a {
        public static final a a = new a(){

            public List<aqv> a(aqu $$0, Predicate<? super cmx> $$1) {
                return $$0.a($$1);
            }

            @Override
            public <T extends bsr> List<T> a(aqu $$0, dxn<bsr, T> $$1, ewx $$2, Predicate<? super T> $$3) {
                return $$0.a($$1, $$2, $$3);
            }
        };

        public List<? extends cmx> a(aqu var1, Predicate<? super cmx> var2);

        public <T extends bsr> List<T> a(aqu var1, dxn<bsr, T> var2, ewx var3, Predicate<? super T> var4);

        public static a a(cmx $$0) {
            return dse$a.a(List.of($$0));
        }

        public static a a(final List<cmx> $$0) {
            return new a(){

                public List<cmx> a(aqu $$02, Predicate<? super cmx> $$1) {
                    return $$0.stream().filter($$1).toList();
                }

                @Override
                public <T extends bsr> List<T> a(aqu $$02, dxn<bsr, T> $$1, ewx $$2, Predicate<? super T> $$3) {
                    return $$0.stream().map($$1::a).filter(Objects::nonNull).filter($$3).toList();
                }
            };
        }
    }
}

