/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class ehb<P extends eha> {
    public static final ehb<ehc> a = ehb.a("trunk_vine", ehc.a);
    public static final ehb<egz> b = ehb.a("leave_vine", egz.a);
    public static final ehb<egy> c = ehb.a("cocoa", egy.a);
    public static final ehb<egx> d = ehb.a("beehive", egx.a);
    public static final ehb<egv> e = ehb.a("alter_ground", egv.a);
    public static final ehb<egw> f = ehb.a("attached_to_leaves", egw.a);
    private final MapCodec<P> g;

    private static <P extends eha> ehb<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.X, $$0, new ehb<P>($$1));
    }

    private ehb(MapCodec<P> $$0) {
        this.g = $$0;
    }

    public MapCodec<P> a() {
        return this.g;
    }
}

