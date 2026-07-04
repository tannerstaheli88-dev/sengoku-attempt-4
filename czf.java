/*
 * Decompiled with CFR 0.152.
 */
public interface czf<T extends cyz<?>> {
    public static final czf<cyq> a = czf.a("crafting");
    public static final czf<czq> b = czf.a("smelting");
    public static final czf<cyk> c = czf.a("blasting");
    public static final czf<czv> d = czf.a("smoking");
    public static final czf<cym> e = czf.a("campfire_cooking");
    public static final czf<czw> f = czf.a("stonecutting");
    public static final czf<czr> g = czf.a("smithing");

    public static <T extends cyz<?>> czf<T> a(final String $$0) {
        return jz.a(lt.q, akr.b($$0), new czf<T>(){

            public String toString() {
                return $$0;
            }
        });
    }
}

