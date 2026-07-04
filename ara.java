/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.longs.Long2ByteMap
 *  it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 */
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;

public class ara
extends aqf {
    public static final int a = 33;
    private static final int c = 4;
    protected final Long2ByteMap b = new Long2ByteOpenHashMap();
    private final Long2ObjectOpenHashMap<azg<aqy<?>>> d = new Long2ObjectOpenHashMap();

    public ara() {
        super(34, 16, 256);
        this.b.defaultReturnValue((byte)33);
    }

    private azg<aqy<?>> g(long $$02) {
        return (azg)this.d.computeIfAbsent($$02, $$0 -> azg.a(4));
    }

    private int a(azg<aqy<?>> $$0) {
        return $$0.isEmpty() ? 34 : $$0.b().b();
    }

    public void a(long $$0, aqy<?> $$1) {
        azg<aqy<?>> $$2 = this.g($$0);
        int $$3 = this.a($$2);
        $$2.add($$1);
        if ($$1.b() < $$3) {
            this.b($$0, $$1.b(), true);
        }
    }

    public void b(long $$0, aqy<?> $$1) {
        azg<aqy<?>> $$2 = this.g($$0);
        $$2.remove($$1);
        if ($$2.isEmpty()) {
            this.d.remove($$0);
        }
        this.b($$0, this.a($$2), false);
    }

    public <T> void a(aqz<T> $$0, dcd $$1, int $$2, T $$3) {
        this.a($$1.a(), new aqy<T>($$0, $$2, $$3));
    }

    public <T> void b(aqz<T> $$0, dcd $$1, int $$2, T $$3) {
        aqy<T> $$4 = new aqy<T>($$0, $$2, $$3);
        this.b($$1.a(), $$4);
    }

    public void a(int $$0) {
        ArrayList<Pair> $$1 = new ArrayList<Pair>();
        for (Long2ObjectMap.Entry $$2 : this.d.long2ObjectEntrySet()) {
            for (aqy $$3 : (azg)$$2.getValue()) {
                if ($$3.a() != aqz.c) continue;
                $$1.add(Pair.of((Object)$$3, (Object)$$2.getLongKey()));
            }
        }
        for (Pair $$4 : $$1) {
            Long $$5 = (Long)$$4.getSecond();
            aqy $$6 = (aqy)$$4.getFirst();
            this.b($$5, $$6);
            dcd $$7 = new dcd($$5);
            aqz $$8 = $$6.a();
            this.a($$8, $$7, $$0, $$7);
        }
    }

    @Override
    protected int b(long $$0) {
        azg $$1 = (azg)this.d.get($$0);
        if ($$1 == null || $$1.isEmpty()) {
            return Integer.MAX_VALUE;
        }
        return ((aqy)$$1.b()).b();
    }

    public int a(dcd $$0) {
        return this.c($$0.a());
    }

    @Override
    protected int c(long $$0) {
        return this.b.get($$0);
    }

    @Override
    protected void a(long $$0, int $$1) {
        if ($$1 >= 33) {
            this.b.remove($$0);
        } else {
            this.b.put($$0, (byte)$$1);
        }
    }

    public void a() {
        this.b(Integer.MAX_VALUE);
    }

    public String d(long $$0) {
        azg $$1 = (azg)this.d.get($$0);
        if ($$1 == null || $$1.isEmpty()) {
            return "no_ticket";
        }
        return ((aqy)$$1.b()).toString();
    }
}

