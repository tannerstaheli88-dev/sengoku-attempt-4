/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public final class og {
    public static final og a = og.a("all");
    public static final og b = og.a("texture", a);
    public static final og c = og.a("particle", b);
    public static final og d = og.a("end", a);
    public static final og e = og.a("bottom", d);
    public static final og f = og.a("top", d);
    public static final og g = og.a("front", a);
    public static final og h = og.a("back", a);
    public static final og i = og.a("side", a);
    public static final og j = og.a("north", i);
    public static final og k = og.a("south", i);
    public static final og l = og.a("east", i);
    public static final og m = og.a("west", i);
    public static final og n = og.a("up");
    public static final og o = og.a("down");
    public static final og p = og.a("cross");
    public static final og q = og.a("plant");
    public static final og r = og.a("wall", a);
    public static final og s = og.a("rail");
    public static final og t = og.a("wool");
    public static final og u = og.a("pattern");
    public static final og v = og.a("pane");
    public static final og w = og.a("edge");
    public static final og x = og.a("fan");
    public static final og y = og.a("stem");
    public static final og z = og.a("upperstem");
    public static final og A = og.a("crop");
    public static final og B = og.a("dirt");
    public static final og C = og.a("fire");
    public static final og D = og.a("lantern");
    public static final og E = og.a("platform");
    public static final og F = og.a("unsticky");
    public static final og G = og.a("torch");
    public static final og H = og.a("layer0");
    public static final og I = og.a("layer1");
    public static final og J = og.a("layer2");
    public static final og K = og.a("lit_log");
    public static final og L = og.a("candle");
    public static final og M = og.a("inside");
    public static final og N = og.a("content");
    public static final og O = og.a("inner_top");
    public static final og P = og.a("flowerbed");
    private final String Q;
    @Nullable
    private final og R;

    private static og a(String $$0) {
        return new og($$0, null);
    }

    private static og a(String $$0, og $$1) {
        return new og($$0, $$1);
    }

    private og(String $$0, @Nullable og $$1) {
        this.Q = $$0;
        this.R = $$1;
    }

    public String a() {
        return this.Q;
    }

    @Nullable
    public og b() {
        return this.R;
    }

    public String toString() {
        return "#" + this.Q;
    }
}

