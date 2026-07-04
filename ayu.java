/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.ImmutableMultimap
 *  com.google.common.collect.Multimap
 *  javax.annotation.Nullable
 */
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public interface ayu {
    public ayu a(String var1);

    public void b(String var1);

    public static class a
    implements ayu {
        private final Multimap<String, String> a;
        private final Supplier<String> b;
        @Nullable
        private String c;

        public a() {
            this((Multimap<String, String>)HashMultimap.create(), () -> "");
        }

        private a(Multimap<String, String> $$0, Supplier<String> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        private String c() {
            if (this.c == null) {
                this.c = this.b.get();
            }
            return this.c;
        }

        @Override
        public ayu a(String $$0) {
            return new a(this.a, () -> this.c() + $$0);
        }

        @Override
        public void b(String $$0) {
            this.a.put((Object)this.c(), (Object)$$0);
        }

        public Multimap<String, String> a() {
            return ImmutableMultimap.copyOf(this.a);
        }

        public Optional<String> b() {
            Multimap<String, String> $$02 = this.a();
            if (!$$02.isEmpty()) {
                String $$1 = $$02.asMap().entrySet().stream().map($$0 -> " at " + (String)$$0.getKey() + ": " + String.join((CharSequence)"; ", (Iterable)$$0.getValue())).collect(Collectors.joining("\n"));
                return Optional.of($$1);
            }
            return Optional.empty();
        }
    }
}

