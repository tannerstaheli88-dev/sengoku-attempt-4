/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Optional;

@FunctionalInterface
public interface auh {
    public static final auh b = $$0 -> Optional.empty();

    public Optional<auc> getResource(akr var1);

    default public auc getResourceOrThrow(akr $$0) throws FileNotFoundException {
        return this.getResource($$0).orElseThrow(() -> new FileNotFoundException($$0.toString()));
    }

    default public InputStream open(akr $$0) throws IOException {
        return this.getResourceOrThrow($$0).d();
    }

    default public BufferedReader openAsReader(akr $$0) throws IOException {
        return this.getResourceOrThrow($$0).e();
    }

    public static auh fromMap(Map<akr, auc> $$0) {
        return $$1 -> Optional.ofNullable((auc)$$0.get($$1));
    }
}

