/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap
 */
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import java.util.SequencedMap;

public class gff {
    private final gfk a = new gfk();
    private final gfl b;
    private final gez.a c;
    private final gez.a d;
    private final gfa e;

    public gff(int $$02) {
        this.b = gfl.a($$02);
        SequencedMap $$1 = (SequencedMap)ad.a(new Object2ObjectLinkedOpenHashMap(), (? super T $$0) -> {
            $$0.put((Object)gfo.h(), (Object)this.a.a(gfh.c()));
            $$0.put((Object)gfo.i(), (Object)this.a.a(gfh.e()));
            $$0.put((Object)gfo.a(), (Object)this.a.a(gfh.d()));
            $$0.put((Object)gfo.k(), (Object)this.a.a(gfh.f()));
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfo.b());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfo.c());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfo.d());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfo.e());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfo.f());
            $$0.put((Object)gfo.g(), (Object)new fbf(786432));
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfh.j());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfh.l());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfh.k());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfh.m());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfh.n());
            gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, gfh.i());
            gss.l.forEach($$1 -> gff.a((Object2ObjectLinkedOpenHashMap<gfh, fbf>)$$0, $$1));
        });
        this.d = gez.a(new fbf(1536));
        this.c = gez.a($$1, new fbf(786432));
        this.e = new gfa(this.c);
    }

    private static void a(Object2ObjectLinkedOpenHashMap<gfh, fbf> $$0, gfh $$1) {
        $$0.put((Object)$$1, (Object)new fbf($$1.J()));
    }

    public gfk a() {
        return this.a;
    }

    public gfl b() {
        return this.b;
    }

    public gez.a c() {
        return this.c;
    }

    public gez.a d() {
        return this.d;
    }

    public gfa e() {
        return this.e;
    }
}

