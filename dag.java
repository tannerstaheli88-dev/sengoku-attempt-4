/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class dag
extends Enum<dag>
implements azk {
    public static final /* enum */ dag a = new dag("attacker");
    public static final /* enum */ dag b = new dag("damaging_entity");
    public static final /* enum */ dag c = new dag("victim");
    public static final Codec<dag> d;
    private final String e;
    private static final /* synthetic */ dag[] f;

    public static dag[] values() {
        return (dag[])f.clone();
    }

    public static dag valueOf(String $$0) {
        return Enum.valueOf(dag.class, $$0);
    }

    private dag(String $$0) {
        this.e = $$0;
    }

    @Override
    public String c() {
        return this.e;
    }

    private static /* synthetic */ dag[] a() {
        return new dag[]{a, b, c};
    }

    static {
        f = dag.a();
        d = azk.a(dag::values);
    }
}

