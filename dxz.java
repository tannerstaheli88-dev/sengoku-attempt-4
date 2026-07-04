/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class dxz
extends Record {
    private final int ak;
    public static final jm.c<dxz> a = dxz.a("block_activate");
    public static final jm.c<dxz> b = dxz.a("block_attach");
    public static final jm.c<dxz> c = dxz.a("block_change");
    public static final jm.c<dxz> d = dxz.a("block_close");
    public static final jm.c<dxz> e = dxz.a("block_deactivate");
    public static final jm.c<dxz> f = dxz.a("block_destroy");
    public static final jm.c<dxz> g = dxz.a("block_detach");
    public static final jm.c<dxz> h = dxz.a("block_open");
    public static final jm.c<dxz> i = dxz.a("block_place");
    public static final jm.c<dxz> j = dxz.a("container_close");
    public static final jm.c<dxz> k = dxz.a("container_open");
    public static final jm.c<dxz> l = dxz.a("drink");
    public static final jm.c<dxz> m = dxz.a("eat");
    public static final jm.c<dxz> n = dxz.a("elytra_glide");
    public static final jm.c<dxz> o = dxz.a("entity_damage");
    public static final jm.c<dxz> p = dxz.a("entity_die");
    public static final jm.c<dxz> q = dxz.a("entity_dismount");
    public static final jm.c<dxz> r = dxz.a("entity_interact");
    public static final jm.c<dxz> s = dxz.a("entity_mount");
    public static final jm.c<dxz> t = dxz.a("entity_place");
    public static final jm.c<dxz> u = dxz.a("entity_action");
    public static final jm.c<dxz> v = dxz.a("equip");
    public static final jm.c<dxz> w = dxz.a("explode");
    public static final jm.c<dxz> x = dxz.a("flap");
    public static final jm.c<dxz> y = dxz.a("fluid_pickup");
    public static final jm.c<dxz> z = dxz.a("fluid_place");
    public static final jm.c<dxz> A = dxz.a("hit_ground");
    public static final jm.c<dxz> B = dxz.a("instrument_play");
    public static final jm.c<dxz> C = dxz.a("item_interact_finish");
    public static final jm.c<dxz> D = dxz.a("item_interact_start");
    public static final jm.c<dxz> E = dxz.a("jukebox_play", 10);
    public static final jm.c<dxz> F = dxz.a("jukebox_stop_play", 10);
    public static final jm.c<dxz> G = dxz.a("lightning_strike");
    public static final jm.c<dxz> H = dxz.a("note_block_play");
    public static final jm.c<dxz> I = dxz.a("prime_fuse");
    public static final jm.c<dxz> J = dxz.a("projectile_land");
    public static final jm.c<dxz> K = dxz.a("projectile_shoot");
    public static final jm.c<dxz> L = dxz.a("sculk_sensor_tendrils_clicking");
    public static final jm.c<dxz> M = dxz.a("shear");
    public static final jm.c<dxz> N = dxz.a("shriek", 32);
    public static final jm.c<dxz> O = dxz.a("splash");
    public static final jm.c<dxz> P = dxz.a("step");
    public static final jm.c<dxz> Q = dxz.a("swim");
    public static final jm.c<dxz> R = dxz.a("teleport");
    public static final jm.c<dxz> S = dxz.a("unequip");
    public static final jm.c<dxz> T = dxz.a("resonate_1");
    public static final jm.c<dxz> U = dxz.a("resonate_2");
    public static final jm.c<dxz> V = dxz.a("resonate_3");
    public static final jm.c<dxz> W = dxz.a("resonate_4");
    public static final jm.c<dxz> X = dxz.a("resonate_5");
    public static final jm.c<dxz> Y = dxz.a("resonate_6");
    public static final jm.c<dxz> Z = dxz.a("resonate_7");
    public static final jm.c<dxz> aa = dxz.a("resonate_8");
    public static final jm.c<dxz> ab = dxz.a("resonate_9");
    public static final jm.c<dxz> ac = dxz.a("resonate_10");
    public static final jm.c<dxz> ad = dxz.a("resonate_11");
    public static final jm.c<dxz> ae = dxz.a("resonate_12");
    public static final jm.c<dxz> af = dxz.a("resonate_13");
    public static final jm.c<dxz> ag = dxz.a("resonate_14");
    public static final jm.c<dxz> ah = dxz.a("resonate_15");
    public static final int ai = 16;
    public static final Codec<jm<dxz>> aj = ako.a(lu.G);

    public dxz(int $$0) {
        this.ak = $$0;
    }

    public static jm<dxz> a(jz<dxz> $$0) {
        return a;
    }

    public int a() {
        return this.ak;
    }

    private static jm.c<dxz> a(String $$0) {
        return dxz.a($$0, 16);
    }

    private static jm.c<dxz> a(String $$0, int $$1) {
        return jz.b(lt.a, akr.b($$0), new dxz($$1));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dxz.class, "notificationRadius", "ak"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dxz.class, "notificationRadius", "ak"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dxz.class, "notificationRadius", "ak"}, this, $$0);
    }

    public static final class b
    implements Comparable<b> {
        private final jm<dxz> a;
        private final exc b;
        private final a c;
        private final dyb d;
        private final double e;

        public b(jm<dxz> $$0, exc $$1, a $$2, dyb $$3, exc $$4) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$1.g($$4);
        }

        public int a(b $$0) {
            return Double.compare(this.e, $$0.e);
        }

        public jm<dxz> a() {
            return this.a;
        }

        public exc b() {
            return this.b;
        }

        public a c() {
            return this.c;
        }

        public dyb d() {
            return this.d;
        }

        @Override
        public /* synthetic */ int compareTo(Object object) {
            return this.a((b)object);
        }
    }

    public record a(@Nullable bsr a, @Nullable dtc b) {
        public static a a(@Nullable bsr $$0) {
            return new a($$0, null);
        }

        public static a a(@Nullable dtc $$0) {
            return new a(null, $$0);
        }

        public static a a(@Nullable bsr $$0, @Nullable dtc $$1) {
            return new a($$0, $$1);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "sourceEntity;affectedState", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "sourceEntity;affectedState", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "sourceEntity;affectedState", "a", "b"}, this, $$0);
        }
    }
}

