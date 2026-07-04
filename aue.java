/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface aue
extends auh {
    public Set<String> a();

    public List<auc> a(akr var1);

    public Map<akr, auc> b(String var1, Predicate<akr> var2);

    public Map<akr, List<auc>> c(String var1, Predicate<akr> var2);

    public Stream<asq> b();

    public static final class a
    extends Enum<a>
    implements aue {
        public static final /* enum */ a a = new a();
        private static final /* synthetic */ a[] c;

        public static a[] values() {
            return (a[])c.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        @Override
        public Set<String> a() {
            return Set.of();
        }

        @Override
        public Optional<auc> getResource(akr $$0) {
            return Optional.empty();
        }

        @Override
        public List<auc> a(akr $$0) {
            return List.of();
        }

        @Override
        public Map<akr, auc> b(String $$0, Predicate<akr> $$1) {
            return Map.of();
        }

        @Override
        public Map<akr, List<auc>> c(String $$0, Predicate<akr> $$1) {
            return Map.of();
        }

        @Override
        public Stream<asq> b() {
            return Stream.of(new asq[0]);
        }

        private static /* synthetic */ a[] c() {
            return new a[]{a};
        }

        static {
            c = aue$a.c();
        }
    }
}

