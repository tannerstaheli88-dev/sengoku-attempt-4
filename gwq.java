/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.List;
import java.util.stream.Collectors;

public abstract class gwq
extends fod {
    protected static final int r = 17;
    protected static final int s = 7;
    protected static final long u = 0x140000000L;
    protected static final int v = 0x4C4C4C;
    protected static final int w = 0x6C6C6C;
    protected static final int x = 0x7FFF7F;
    protected static final int y = 0x3366BB;
    protected static final int z = 7107012;
    protected static final int A = 32;
    private final List<gwo> a = Lists.newArrayList();

    public gwq(wz $$0) {
        super($$0);
    }

    protected static int g(int $$0) {
        return 40 + $$0 * 13;
    }

    protected gwo a(gwo $$0) {
        this.a.add($$0);
        return this.a($$0);
    }

    public wz m() {
        return wy.a(this.a.stream().map(gwo::a).collect(Collectors.toList()));
    }
}

