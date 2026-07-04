/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

public class sz {
    private static final Collection<tr> a = Lists.newArrayList();
    private static final Set<String> b = Sets.newHashSet();
    private static final Map<String, Consumer<aqu>> c = Maps.newHashMap();
    private static final Map<String, Consumer<aqu>> d = Maps.newHashMap();
    private static final Set<tr> e = Sets.newHashSet();

    public static void a(Class<?> $$0) {
        Arrays.stream($$0.getDeclaredMethods()).sorted(Comparator.comparing(Method::getName)).forEach(sz::a);
    }

    public static void a(Method $$0) {
        sv $$3;
        String $$1 = $$0.getDeclaringClass().getSimpleName();
        so $$2 = $$0.getAnnotation(so.class);
        if ($$2 != null) {
            a.add(sz.c($$0));
            b.add($$1);
        }
        if (($$3 = $$0.getAnnotation(sv.class)) != null) {
            a.addAll(sz.b($$0));
            b.add($$1);
        }
        sz.a($$0, sm.class, sm::a, c);
        sz.a($$0, sl.class, sl::a, d);
    }

    private static <T extends Annotation> void a(Method $$0, Class<T> $$1, Function<T, String> $$2, Map<String, Consumer<aqu>> $$3) {
        String $$5;
        Consumer<?> $$6;
        T $$4 = $$0.getAnnotation($$1);
        if ($$4 != null && ($$6 = $$3.putIfAbsent($$5 = $$2.apply($$4), sz.d($$0))) != null) {
            throw new RuntimeException("Hey, there should only be one " + String.valueOf($$1) + " method per batch. Batch '" + $$5 + "' has more than one!");
        }
    }

    public static Stream<tr> a(String $$0) {
        return a.stream().filter($$1 -> sz.a($$1, $$0));
    }

    public static Collection<tr> a() {
        return a;
    }

    public static Collection<String> b() {
        return b;
    }

    public static boolean b(String $$0) {
        return b.contains($$0);
    }

    public static Consumer<aqu> c(String $$02) {
        return c.getOrDefault($$02, $$0 -> {});
    }

    public static Consumer<aqu> d(String $$02) {
        return d.getOrDefault($$02, $$0 -> {});
    }

    public static Optional<tr> e(String $$0) {
        return sz.a().stream().filter($$1 -> $$1.c().equalsIgnoreCase($$0)).findFirst();
    }

    public static tr f(String $$0) {
        Optional<tr> $$1 = sz.e($$0);
        if ($$1.isEmpty()) {
            throw new IllegalArgumentException("Can't find the test function for " + $$0);
        }
        return $$1.get();
    }

    private static Collection<tr> b(Method $$0) {
        try {
            Object $$1 = $$0.getDeclaringClass().newInstance();
            return (Collection)$$0.invoke($$1, new Object[0]);
        }
        catch (ReflectiveOperationException $$2) {
            throw new RuntimeException($$2);
        }
    }

    private static tr c(Method $$0) {
        so $$1 = $$0.getAnnotation(so.class);
        String $$2 = $$0.getDeclaringClass().getSimpleName();
        String $$3 = $$2.toLowerCase();
        String $$4 = $$3 + "." + $$0.getName().toLowerCase();
        String $$5 = $$1.g().isEmpty() ? $$4 : $$3 + "." + $$1.g();
        String $$6 = $$1.b();
        dmm $$7 = tn.a($$1.d());
        return new tr($$6, $$4, $$5, $$7, $$1.a(), $$1.h(), $$1.e(), $$1.f(), $$1.j(), $$1.i(), $$1.c(), sz.d($$0));
    }

    private static Consumer<?> d(Method $$0) {
        return $$1 -> {
            try {
                Object $$2 = $$0.getDeclaringClass().newInstance();
                $$0.invoke($$2, $$1);
            }
            catch (InvocationTargetException $$3) {
                if ($$3.getCause() instanceof RuntimeException) {
                    throw (RuntimeException)$$3.getCause();
                }
                throw new RuntimeException($$3.getCause());
            }
            catch (ReflectiveOperationException $$4) {
                throw new RuntimeException($$4);
            }
        };
    }

    private static boolean a(tr $$0, String $$1) {
        return $$0.c().toLowerCase().startsWith($$1.toLowerCase() + ".");
    }

    public static Stream<tr> c() {
        return e.stream();
    }

    public static void a(tr $$0) {
        e.add($$0);
    }

    public static void d() {
        e.clear();
    }
}

