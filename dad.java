/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.UnaryOperator;

public interface dad {
    public static final Codec<kp<?>> a = Codec.lazyInitialized(() -> lt.au.r());
    public static final Codec<km> b = km.a(a);
    public static final kp<List<daa<dau>>> c = dad.a("damage_protection", $$0 -> $$0.a(daa.a(dau.b, eum.t).listOf()));
    public static final kp<List<daa<dap>>> d = dad.a("damage_immunity", $$0 -> $$0.a(daa.a(dap.b, eum.t).listOf()));
    public static final kp<List<daa<dau>>> e = dad.a("damage", $$0 -> $$0.a(daa.a(dau.b, eum.t).listOf()));
    public static final kp<List<daa<dau>>> f = dad.a("smash_damage_per_fallen_block", $$0 -> $$0.a(daa.a(dau.b, eum.t).listOf()));
    public static final kp<List<daa<dau>>> g = dad.a("knockback", $$0 -> $$0.a(daa.a(dau.b, eum.t).listOf()));
    public static final kp<List<daa<dau>>> h = dad.a("armor_effectiveness", $$0 -> $$0.a(daa.a(dau.b, eum.t).listOf()));
    public static final kp<List<dak<das>>> i = dad.a("post_attack", $$0 -> $$0.a(dak.a(das.b, eum.t).listOf()));
    public static final kp<List<daa<das>>> j = dad.a("hit_block", $$0 -> $$0.a(daa.a(das.b, eum.x).listOf()));
    public static final kp<List<daa<dau>>> k = dad.a("item_damage", $$0 -> $$0.a(daa.a(dau.b, eum.u).listOf()));
    public static final kp<List<dar>> l = dad.a("attributes", $$0 -> $$0.a(dar.a.codec().listOf()));
    public static final kp<List<dak<dau>>> m = dad.a("equipment_drops", $$0 -> $$0.a(dak.b(dau.b, eum.t).listOf()));
    public static final kp<List<daa<dat>>> n = dad.a("location_changed", $$0 -> $$0.a(daa.a(dat.c, eum.v).listOf()));
    public static final kp<List<daa<das>>> o = dad.a("tick", $$0 -> $$0.a(daa.a(das.b, eum.w).listOf()));
    public static final kp<List<daa<dau>>> p = dad.a("ammo_use", $$0 -> $$0.a(daa.a(dau.b, eum.u).listOf()));
    public static final kp<List<daa<dau>>> q = dad.a("projectile_piercing", $$0 -> $$0.a(daa.a(dau.b, eum.u).listOf()));
    public static final kp<List<daa<das>>> r = dad.a("projectile_spawned", $$0 -> $$0.a(daa.a(das.b, eum.w).listOf()));
    public static final kp<List<daa<dau>>> s = dad.a("projectile_spread", $$0 -> $$0.a(daa.a(dau.b, eum.w).listOf()));
    public static final kp<List<daa<dau>>> t = dad.a("projectile_count", $$0 -> $$0.a(daa.a(dau.b, eum.w).listOf()));
    public static final kp<List<daa<dau>>> u = dad.a("trident_return_acceleration", $$0 -> $$0.a(daa.a(dau.b, eum.w).listOf()));
    public static final kp<List<daa<dau>>> v = dad.a("fishing_time_reduction", $$0 -> $$0.a(daa.a(dau.b, eum.w).listOf()));
    public static final kp<List<daa<dau>>> w = dad.a("fishing_luck_bonus", $$0 -> $$0.a(daa.a(dau.b, eum.w).listOf()));
    public static final kp<List<daa<dau>>> x = dad.a("block_experience", $$0 -> $$0.a(daa.a(dau.b, eum.u).listOf()));
    public static final kp<List<daa<dau>>> y = dad.a("mob_experience", $$0 -> $$0.a(daa.a(dau.b, eum.w).listOf()));
    public static final kp<List<daa<dau>>> z = dad.a("repair_with_xp", $$0 -> $$0.a(daa.a(dau.b, eum.u).listOf()));
    public static final kp<dau> A = dad.a("crossbow_charge_time", $$0 -> $$0.a(dau.b));
    public static final kp<List<ctc.a>> B = dad.a("crossbow_charging_sounds", $$0 -> $$0.a(ctc.a.a.listOf()));
    public static final kp<List<jm<avo>>> C = dad.a("trident_sound", $$0 -> $$0.a(avo.b.listOf()));
    public static final kp<azs> D = dad.a("prevent_equipment_drop", $$0 -> $$0.a(azs.b));
    public static final kp<azs> E = dad.a("prevent_armor_change", $$0 -> $$0.a(azs.b));
    public static final kp<dau> F = dad.a("trident_spin_attack_strength", $$0 -> $$0.a(dau.b));

    public static kp<?> a(jz<kp<?>> $$0) {
        return c;
    }

    private static <T> kp<T> a(String $$0, UnaryOperator<kp.a<T>> $$1) {
        return jz.a(lt.au, $$0, ((kp.a)$$1.apply(kp.a())).b());
    }
}

