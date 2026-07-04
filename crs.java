/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.ints.IntList
 *  it.unimi.dsi.fastutil.ints.IntLists
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntLists;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class crs {
    private static final List<crr> b = ad.a(new ArrayList(), (? super T $$0) -> {
        crs.a((List<crr>)$$0, "contents", 0);
        crs.a((List<crr>)$$0, "container.", 0, 54);
        crs.a((List<crr>)$$0, "hotbar.", 0, 9);
        crs.a((List<crr>)$$0, "inventory.", 9, 27);
        crs.a((List<crr>)$$0, "enderchest.", 200, 27);
        crs.a((List<crr>)$$0, "villager.", 300, 8);
        crs.a((List<crr>)$$0, "horse.", 500, 15);
        int $$1 = bsy.a.a(98);
        int $$2 = bsy.b.a(98);
        crs.a((List<crr>)$$0, "weapon", $$1);
        crs.a((List<crr>)$$0, "weapon.mainhand", $$1);
        crs.a((List<crr>)$$0, "weapon.offhand", $$2);
        crs.a((List<crr>)$$0, "weapon.*", new int[]{$$1, $$2});
        int $$3 = bsy.f.a(100);
        int $$4 = bsy.e.a(100);
        int $$5 = bsy.d.a(100);
        int $$6 = bsy.c.a(100);
        int $$7 = bsy.g.a(105);
        crs.a((List<crr>)$$0, "armor.head", $$3);
        crs.a((List<crr>)$$0, "armor.chest", $$4);
        crs.a((List<crr>)$$0, "armor.legs", $$5);
        crs.a((List<crr>)$$0, "armor.feet", $$6);
        crs.a((List<crr>)$$0, "armor.body", $$7);
        crs.a((List<crr>)$$0, "armor.*", $$3, $$4, $$5, $$6, $$7);
        crs.a((List<crr>)$$0, "horse.saddle", 400);
        crs.a((List<crr>)$$0, "horse.chest", 499);
        crs.a((List<crr>)$$0, "player.cursor", 499);
        crs.a((List<crr>)$$0, "player.crafting.", 500, 4);
    });
    public static final Codec<crr> a = azk.b(() -> b.toArray(new crr[0]));
    private static final Function<String, crr> c = azk.a((azk[])b.toArray(new crr[0]), (T $$0) -> $$0);

    private static crr a(String $$0, int $$1) {
        return crr.a($$0, IntLists.singleton((int)$$1));
    }

    private static crr a(String $$0, IntList $$1) {
        return crr.a($$0, IntLists.unmodifiable((IntList)$$1));
    }

    private static crr a(String $$0, int ... $$1) {
        return crr.a($$0, IntList.of((int[])$$1));
    }

    private static void a(List<crr> $$0, String $$1, int $$2) {
        $$0.add(crs.a($$1, $$2));
    }

    private static void a(List<crr> $$0, String $$1, int $$2, int $$3) {
        IntArrayList $$4 = new IntArrayList($$3);
        for (int $$5 = 0; $$5 < $$3; ++$$5) {
            int $$6 = $$2 + $$5;
            $$0.add(crs.a($$1 + $$5, $$6));
            $$4.add($$6);
        }
        $$0.add(crs.a($$1 + "*", (IntList)$$4));
    }

    private static void a(List<crr> $$0, String $$1, int ... $$2) {
        $$0.add(crs.a($$1, $$2));
    }

    @Nullable
    public static crr a(String $$0) {
        return c.apply($$0);
    }

    public static Stream<String> a() {
        return b.stream().map(azk::c);
    }

    public static Stream<String> b() {
        return b.stream().filter($$0 -> $$0.b() == 1).map(azk::c);
    }
}

