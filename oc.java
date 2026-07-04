/*
 * Decompiled with CFR 0.152.
 */
public class oc {
    @Deprecated
    public static akr a(String $$0) {
        return akr.b("block/" + $$0);
    }

    public static akr b(String $$0) {
        return akr.b("item/" + $$0);
    }

    public static akr a(dfy $$0, String $$12) {
        akr $$2 = lt.e.b($$0);
        return $$2.a($$1 -> "block/" + $$1 + $$12);
    }

    public static akr a(dfy $$0) {
        akr $$1 = lt.e.b($$0);
        return $$1.f("block/");
    }

    public static akr a(cul $$0) {
        akr $$1 = lt.g.b($$0);
        return $$1.f("item/");
    }

    public static akr a(cul $$0, String $$12) {
        akr $$2 = lt.g.b($$0);
        return $$2.a($$1 -> "item/" + $$1 + $$12);
    }
}

