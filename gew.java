/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Map;
import javax.annotation.Nullable;

public class gew {
    public final Int2ObjectMap<gsu> a = new Int2ObjectOpenHashMap(256);
    private final Int2ObjectMap<gsm> b = new Int2ObjectOpenHashMap(256);
    private final gst c;

    public gew(gst $$0) {
        this.c = $$0;
    }

    public gsm a(cuq $$0) {
        gsm $$1 = this.a($$0.g());
        return $$1 == null ? this.c.a() : $$1;
    }

    @Nullable
    public gsm a(cul $$0) {
        return (gsm)this.b.get(gew.b($$0));
    }

    private static int b(cul $$0) {
        return cul.a($$0);
    }

    public void a(cul $$0, gsu $$1) {
        this.a.put(gew.b($$0), (Object)$$1);
    }

    public gst a() {
        return this.c;
    }

    public void b() {
        this.b.clear();
        for (Map.Entry $$0 : this.a.entrySet()) {
            this.b.put((Integer)$$0.getKey(), (Object)this.c.a((gsu)$$0.getValue()));
        }
    }
}

