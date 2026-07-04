/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 */
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@FunctionalInterface
public interface elf {
    public static final elf a = $$0 -> $$0;

    public akq<elb> lookup(akq<elb> var1);

    public static elf create(List<eld> $$0, jd $$1, long $$22) {
        if ($$0.isEmpty()) {
            return a;
        }
        ayw $$3 = ayw.a($$22).e().a($$1);
        ImmutableMap.Builder $$4 = ImmutableMap.builder();
        $$0.forEach($$2 -> $$2.a($$3, (arg_0, arg_1) -> ((ImmutableMap.Builder)$$4).put(arg_0, arg_1)));
        ImmutableMap $$5 = $$4.build();
        return arg_0 -> elf.a((Map)$$5, arg_0);
    }

    private static /* synthetic */ akq a(Map $$0, akq $$1) {
        return Objects.requireNonNull($$0.getOrDefault($$1, $$1), () -> "alias " + String.valueOf($$1) + " was mapped to null value");
    }
}

