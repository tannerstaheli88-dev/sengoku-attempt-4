/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class csg
extends Record {
    private final Map<csf.a, Integer> b;
    private final int c;
    private final jm<avo> d;
    private final Supplier<cyw> e;
    private final List<a> f;
    private final float g;
    private final float h;
    public static final Codec<jm<csg>> a = lt.ap.s();

    public csg(Map<csf.a, Integer> $$0, int $$1, jm<avo> $$2, Supplier<cyw> $$3, List<a> $$4, float $$5, float $$6) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
    }

    public int a(csf.a $$0) {
        return this.b.getOrDefault($$0, 0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{csg.class, "defense;enchantmentValue;equipSound;repairIngredient;layers;toughness;knockbackResistance", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{csg.class, "defense;enchantmentValue;equipSound;repairIngredient;layers;toughness;knockbackResistance", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{csg.class, "defense;enchantmentValue;equipSound;repairIngredient;layers;toughness;knockbackResistance", "b", "c", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public Map<csf.a, Integer> a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public jm<avo> c() {
        return this.d;
    }

    public Supplier<cyw> d() {
        return this.e;
    }

    public List<a> e() {
        return this.f;
    }

    public float f() {
        return this.g;
    }

    public float g() {
        return this.h;
    }

    public static final class a {
        private final akr a;
        private final String b;
        private final boolean c;
        private final akr d;
        private final akr e;

        public a(akr $$0, String $$1, boolean $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = this.b(true);
            this.e = this.b(false);
        }

        public a(akr $$0) {
            this($$0, "", false);
        }

        private akr b(boolean $$0) {
            return this.a.a($$1 -> "textures/models/armor/" + this.a.a() + "_layer_" + ($$0 ? 2 : 1) + this.b + ".png");
        }

        public akr a(boolean $$0) {
            return $$0 ? this.d : this.e;
        }

        public boolean a() {
            return this.c;
        }
    }
}

