/*
 * Decompiled with CFR 0.152.
 */
import net.minecraft.server.MinecraftServer;

public final class bnj
extends Enum<bnj> {
    public static final /* enum */ bnj a = new bnj("client");
    public static final /* enum */ bnj b = new bnj("server");
    private final String c;
    private static final /* synthetic */ bnj[] d;

    public static bnj[] values() {
        return (bnj[])d.clone();
    }

    public static bnj valueOf(String $$0) {
        return Enum.valueOf(bnj.class, $$0);
    }

    private bnj(String $$0) {
        this.c = $$0;
    }

    public static bnj a(MinecraftServer $$0) {
        return $$0.n() ? b : a;
    }

    public String a() {
        return this.c;
    }

    private static /* synthetic */ bnj[] b() {
        return new bnj[]{a, b};
    }

    static {
        d = bnj.b();
    }
}

