/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;

public interface asq
extends AutoCloseable {
    public static final String a = ".mcmeta";
    public static final String b = "pack.mcmeta";

    @Nullable
    public atw<InputStream> a(String ... var1);

    @Nullable
    public atw<InputStream> a(ass var1, akr var2);

    public void a(ass var1, String var2, String var3, a var4);

    public Set<String> a(ass var1);

    @Nullable
    public <T> T a(atd<T> var1) throws IOException;

    public asp a();

    default public String b() {
        return this.a().a();
    }

    default public Optional<atl> c() {
        return this.a().d();
    }

    @Override
    public void close();

    @FunctionalInterface
    public static interface a
    extends BiConsumer<akr, atw<InputStream>> {
    }
}

