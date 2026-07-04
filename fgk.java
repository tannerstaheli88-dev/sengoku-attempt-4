/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.nio.file.Path;
import org.slf4j.Logger;

public class fgk {
    private static final Logger b = LogUtils.getLogger();
    public static final int a = 9;
    private final Path c;
    private final DataFixer d;
    private final ged[] e = new ged[9];
    private boolean f;

    public fgk(Path $$0, DataFixer $$1) {
        this.c = $$0.resolve("hotbar.nbt");
        this.d = $$1;
        for (int $$2 = 0; $$2 < 9; ++$$2) {
            this.e[$$2] = new ged();
        }
    }

    private void b() {
        try {
            ub $$02 = uo.a(this.c);
            if ($$02 == null) {
                return;
            }
            int $$1 = uq.b($$02, 1343);
            $$02 = azw.d.a(this.d, $$02, $$1);
            for (int $$2 = 0; $$2 < 9; ++$$2) {
                this.e[$$2] = ged.a.parse((DynamicOps)up.a, (Object)$$02.c(String.valueOf($$2))).resultOrPartial($$0 -> b.warn("Failed to parse hotbar: {}", $$0)).orElseGet(ged::new);
            }
        }
        catch (Exception $$3) {
            b.error("Failed to load creative mode options", (Throwable)$$3);
        }
    }

    public void a() {
        try {
            ub $$0 = uq.e(new ub());
            for (int $$1 = 0; $$1 < 9; ++$$1) {
                ged $$2 = this.a($$1);
                DataResult $$3 = ged.a.encodeStart((DynamicOps)up.a, (Object)$$2);
                $$0.a(String.valueOf($$1), (uy)$$3.getOrThrow());
            }
            uo.b($$0, this.c);
        }
        catch (Exception $$4) {
            b.error("Failed to save creative mode options", (Throwable)$$4);
        }
    }

    public ged a(int $$0) {
        if (!this.f) {
            this.b();
            this.f = true;
        }
        return this.e[$$0];
    }
}

