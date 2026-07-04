/*
 * Decompiled with CFR 0.152.
 */
public interface dbp {
    public static final akq<dbj> a = dbp.a("mob_spawn_equipment");
    public static final akq<dbj> b = dbp.a("pillager_spawn_crossbow");
    public static final akq<dbj> c = dbp.a("raid/pillager_post_wave_3");
    public static final akq<dbj> d = dbp.a("raid/pillager_post_wave_5");
    public static final akq<dbj> e = dbp.a("raid/vindicator");
    public static final akq<dbj> f = dbp.a("raid/vindicator_post_wave_5");
    public static final akq<dbj> g = dbp.a("enderman_loot_drop");

    public static void a(qq<dbj> $$0) {
        jn<dac> $$1 = $$0.a(lu.aL);
        $$0.a(a, new dbm($$1.b(awh.l), 5, 17));
        $$0.a(b, new dbn($$1.b(dah.K), bpt.a(1)));
        $$0.a(c, new dbn($$1.b(dah.J), bpt.a(1)));
        $$0.a(d, new dbn($$1.b(dah.J), bpt.a(2)));
        $$0.a(e, new dbn($$1.b(dah.n), bpt.a(1)));
        $$0.a(f, new dbn($$1.b(dah.n), bpt.a(2)));
        $$0.a(g, new dbn($$1.b(dah.v), bpt.a(1)));
    }

    public static akq<dbj> a(String $$0) {
        return akq.a(lu.aM, akr.b($$0));
    }
}

