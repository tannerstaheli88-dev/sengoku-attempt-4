/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface arz {
    public static final arz a = new arz(){

        @Override
        public void a() {
        }

        @Override
        public void b() {
        }

        @Override
        public CompletableFuture<arm> a(String $$0) {
            return CompletableFuture.completedFuture(arm.a($$0));
        }

        @Override
        public CompletableFuture<List<arm>> a(List<String> $$0) {
            return CompletableFuture.completedFuture((List)$$0.stream().map(arm::a).collect(ImmutableList.toImmutableList()));
        }
    };

    public void a();

    public void b();

    public CompletableFuture<arm> a(String var1);

    public CompletableFuture<List<arm>> a(List<String> var1);
}

