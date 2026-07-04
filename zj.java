/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class zj {
    private static final Logger a = LogUtils.getLogger();

    public static <T extends wf> void a(zg<T> $$0, T $$1, aqu $$2) throws ald {
        zj.a($$0, $$1, $$2.o());
    }

    public static <T extends wf> void a(zg<T> $$0, T $$1, bph<?> $$2) throws ald {
        if (!$$2.bx()) {
            $$2.c(() -> {
                if ($$1.a($$0)) {
                    try {
                        $$0.a($$1);
                    }
                    catch (Exception $$2) {
                        z $$3;
                        if ($$2 instanceof z && ($$3 = (z)$$2).getCause() instanceof OutOfMemoryError) {
                            throw zj.a($$2, $$0, $$1);
                        }
                        $$1.a($$0, $$2);
                    }
                } else {
                    a.debug("Ignoring packet due to disconnection: {}", (Object)$$0);
                }
            });
            throw ald.a;
        }
    }

    public static <T extends wf> z a(Exception $$0, zg<T> $$1, T $$2) {
        if ($$0 instanceof z) {
            z $$3 = (z)$$0;
            zj.a($$3.a(), $$2, $$1);
            return $$3;
        }
        o $$4 = o.a($$0, "Main thread packet handler");
        zj.a($$4, $$2, $$1);
        return new z($$4);
    }

    public static <T extends wf> void a(o $$0, T $$1, @Nullable zg<T> $$2) {
        if ($$2 != null) {
            p $$3 = $$0.a("Incoming Packet");
            $$3.a("Type", () -> $$2.a().toString());
            $$3.a("Is Terminal", () -> Boolean.toString($$2.d()));
            $$3.a("Is Skippable", () -> Boolean.toString($$2.c()));
        }
        $$1.a($$0);
    }
}

