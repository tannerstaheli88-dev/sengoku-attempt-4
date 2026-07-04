/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class end
extends Enum<end>
implements azk {
    public static final /* enum */ end a = new end("ignore_waterlogging");
    public static final /* enum */ end b = new end("apply_waterlogging");
    public static Codec<end> c;
    private final String d;
    private static final /* synthetic */ end[] e;

    public static end[] values() {
        return (end[])e.clone();
    }

    public static end valueOf(String $$0) {
        return Enum.valueOf(end.class, $$0);
    }

    private end(String $$0) {
        this.d = $$0;
    }

    @Override
    public String c() {
        return this.d;
    }

    private static /* synthetic */ end[] a() {
        return new end[]{a, b};
    }

    static {
        e = end.a();
        c = azk.b(end::values);
    }
}

