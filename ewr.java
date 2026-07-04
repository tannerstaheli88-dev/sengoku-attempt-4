/*
 * Decompiled with CFR 0.152.
 */
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class ewr
extends Exception {
    private final Path a;
    private final List<ewt> b;

    public ewr(Path $$0, List<ewt> $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    @Override
    public String getMessage() {
        return ewr.a(this.a, this.b);
    }

    public static String a(Path $$02, List<ewt> $$1) {
        return "Failed to validate '" + String.valueOf($$02) + "'. Found forbidden symlinks: " + $$1.stream().map($$0 -> String.valueOf($$0.a()) + "->" + String.valueOf($$0.b())).collect(Collectors.joining(", "));
    }
}

