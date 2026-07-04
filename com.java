/*
 * Decompiled with CFR 0.152.
 */
public class com {
    public static final com a = com.a("core");
    public static final com b = com.a("idle");
    public static final com c = com.a("work");
    public static final com d = com.a("play");
    public static final com e = com.a("rest");
    public static final com f = com.a("meet");
    public static final com g = com.a("panic");
    public static final com h = com.a("raid");
    public static final com i = com.a("pre_raid");
    public static final com j = com.a("hide");
    public static final com k = com.a("fight");
    public static final com l = com.a("celebrate");
    public static final com m = com.a("admire_item");
    public static final com n = com.a("avoid");
    public static final com o = com.a("ride");
    public static final com p = com.a("play_dead");
    public static final com q = com.a("long_jump");
    public static final com r = com.a("ram");
    public static final com s = com.a("tongue");
    public static final com t = com.a("swim");
    public static final com u = com.a("lay_spawn");
    public static final com v = com.a("sniff");
    public static final com w = com.a("investigate");
    public static final com x = com.a("roar");
    public static final com y = com.a("emerge");
    public static final com z = com.a("dig");
    private final String A;
    private final int B;

    private com(String $$0) {
        this.A = $$0;
        this.B = $$0.hashCode();
    }

    public String a() {
        return this.A;
    }

    private static com a(String $$0) {
        return jz.a(lt.C, $$0, new com($$0));
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 == null || this.getClass() != $$0.getClass()) {
            return false;
        }
        com $$1 = (com)$$0;
        return this.A.equals($$1.A);
    }

    public int hashCode() {
        return this.B;
    }

    public String toString() {
        return this.a();
    }
}

