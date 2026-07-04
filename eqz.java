/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PushbackInputStream;
import java.util.Map;
import java.util.function.BiFunction;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class eqz {
    private static final Logger a = LogUtils.getLogger();
    private final Map<String, eql> b = Maps.newHashMap();
    private final DataFixer c;
    private final jo.a d;
    private final File e;

    public eqz(File $$0, DataFixer $$1, jo.a $$2) {
        this.c = $$1;
        this.e = $$0;
        this.d = $$2;
    }

    private File a(String $$0) {
        return new File(this.e, $$0 + ".dat");
    }

    public <T extends eql> T a(eql.a<T> $$0, String $$1) {
        T $$2 = this.b($$0, $$1);
        if ($$2 != null) {
            return $$2;
        }
        eql $$3 = (eql)$$0.a().get();
        this.a($$1, $$3);
        return (T)$$3;
    }

    @Nullable
    public <T extends eql> T b(eql.a<T> $$0, String $$1) {
        eql $$2 = this.b.get($$1);
        if ($$2 == null && !this.b.containsKey($$1)) {
            $$2 = this.a($$0.b(), $$0.c(), $$1);
            this.b.put($$1, $$2);
        }
        return (T)$$2;
    }

    @Nullable
    private <T extends eql> T a(BiFunction<ub, jo.a, T> $$0, azw $$1, String $$2) {
        try {
            File $$3 = this.a($$2);
            if ($$3.exists()) {
                ub $$4 = this.a($$2, $$1, ab.b().d().c());
                return (T)((eql)$$0.apply($$4.p("data"), this.d));
            }
        }
        catch (Exception $$5) {
            a.error("Error loading saved data: {}", (Object)$$2, (Object)$$5);
        }
        return null;
    }

    public void a(String $$0, eql $$1) {
        this.b.put($$0, $$1);
    }

    /*
     * WARNING - void declaration
     */
    public ub a(String $$0, azw $$1, int $$2) throws IOException {
        File $$3 = this.a($$0);
        try (FileInputStream $$4 = new FileInputStream($$3);){
            ub ub2;
            try (PushbackInputStream $$5 = new PushbackInputStream(new axx($$4), 2);){
                void $$9;
                if (this.a($$5)) {
                    ub $$6 = uo.a($$5, uk.a());
                } else {
                    try (DataInputStream $$7 = new DataInputStream($$5);){
                        ub $$8 = uo.a($$7);
                    }
                }
                int $$10 = uq.b((ub)$$9, 1343);
                ub2 = $$1.a(this.c, (ub)$$9, $$10, $$2);
            }
            return ub2;
        }
    }

    private boolean a(PushbackInputStream $$0) throws IOException {
        int $$4;
        byte[] $$1 = new byte[2];
        boolean $$2 = false;
        int $$3 = $$0.read($$1, 0, 2);
        if ($$3 == 2 && ($$4 = ($$1[1] & 0xFF) << 8 | $$1[0] & 0xFF) == 35615) {
            $$2 = true;
        }
        if ($$3 != 0) {
            $$0.unread($$1, 0, $$3);
        }
        return $$2;
    }

    public void a() {
        this.b.forEach(($$0, $$1) -> {
            if ($$1 != null) {
                $$1.a(this.a((String)$$0), this.d);
            }
        });
    }
}

