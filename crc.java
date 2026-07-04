/*
 * Decompiled with CFR 0.152.
 */
public class crc<T extends cpu>
implements cpi {
    public static final crc<cqc> a = crc.a("generic_9x1", cqc::a);
    public static final crc<cqc> b = crc.a("generic_9x2", cqc::b);
    public static final crc<cqc> c = crc.a("generic_9x3", cqc::c);
    public static final crc<cqc> d = crc.a("generic_9x4", cqc::d);
    public static final crc<cqc> e = crc.a("generic_9x5", cqc::e);
    public static final crc<cqc> f = crc.a("generic_9x6", cqc::f);
    public static final crc<cqo> g = crc.a("generic_3x3", cqo::new);
    public static final crc<cqj> h = crc.a("crafter_3x3", cqj::new);
    public static final crc<cpw> i = crc.a("anvil", cpw::new);
    public static final crc<cpy> j = crc.a("beacon", cpy::new);
    public static final crc<cpz> k = crc.a("blast_furnace", cpz::new);
    public static final crc<cqa> l = crc.a("brewing_stand", cqa::new);
    public static final crc<cqm> m = crc.a("crafting", cqm::new);
    public static final crc<cqp> n = crc.a("enchantment", cqp::new);
    public static final crc<cqr> o = crc.a("furnace", cqr::new);
    public static final crc<cqt> p = crc.a("grindstone", cqt::new);
    public static final crc<cqu> q = crc.a("hopper", cqu::new);
    public static final crc<cqz> r = crc.a("lectern", ($$0, $$1) -> new cqz($$0));
    public static final crc<cra> s = crc.a("loom", cra::new);
    public static final crc<cre> t = crc.a("merchant", cre::new);
    public static final crc<crn> u = crc.a("shulker_box", crn::new);
    public static final crc<crt> v = crc.a("smithing", crt::new);
    public static final crc<cru> w = crc.a("smoker", cru::new);
    public static final crc<cqb> x = crc.a("cartography_table", cqb::new);
    public static final crc<crw> y = crc.a("stonecutter", crw::new);
    private final cpl z;
    private final a<T> A;

    private static <T extends cpu> crc<T> a(String $$0, a<T> $$1) {
        return jz.a(lt.p, $$0, new crc<T>($$1, cpn.f));
    }

    private static <T extends cpu> crc<T> a(String $$0, a<T> $$1, cpj ... $$2) {
        return jz.a(lt.p, $$0, new crc<T>($$1, cpn.d.a($$2)));
    }

    private crc(a<T> $$0, cpl $$1) {
        this.A = $$0;
        this.z = $$1;
    }

    public T a(int $$0, cmw $$1) {
        return this.A.create($$0, $$1);
    }

    @Override
    public cpl i() {
        return this.z;
    }

    static interface a<T extends cpu> {
        public T create(int var1, cmw var2);
    }
}

