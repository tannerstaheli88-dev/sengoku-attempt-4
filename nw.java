/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public final class nw {
    private static final nw a = new nw((List<duf.a<?>>)ImmutableList.of());
    private static final Comparator<duf.a<?>> b = Comparator.comparing($$0 -> $$0.a().f());
    private final List<duf.a<?>> c;

    public nw a(duf.a<?> $$0) {
        return new nw((List<duf.a<?>>)ImmutableList.builder().addAll(this.c).add($$0).build());
    }

    public nw a(nw $$0) {
        return new nw((List<duf.a<?>>)ImmutableList.builder().addAll(this.c).addAll($$0.c).build());
    }

    private nw(List<duf.a<?>> $$0) {
        this.c = $$0;
    }

    public static nw a() {
        return a;
    }

    public static nw a(duf.a<?> ... $$0) {
        return new nw((List<duf.a<?>>)ImmutableList.copyOf((Object[])$$0));
    }

    public boolean equals(Object $$0) {
        return this == $$0 || $$0 instanceof nw && this.c.equals(((nw)$$0).c);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String b() {
        return this.c.stream().sorted(b).map(duf.a::toString).collect(Collectors.joining(","));
    }

    public String toString() {
        return this.b();
    }
}

