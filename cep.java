/*
 * Decompiled with CFR 0.152.
 */
public interface cep {
    public static final cep a = cep.a("zombie_villager_cured");
    public static final cep b = cep.a("golem_killed");
    public static final cep c = cep.a("villager_hurt");
    public static final cep d = cep.a("villager_killed");
    public static final cep e = cep.a("trade");

    public static cep a(final String $$0) {
        return new cep(){

            public String toString() {
                return $$0;
            }
        };
    }
}

