/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.slf4j.Logger;

public class jc {
    private static final Logger c = LogUtils.getLogger();
    public static final Map<ji, j> a = ad.a(Maps.newEnumMap(ji.class), (? super T $$0) -> {
        $$0.put(ji.d, j.a());
        $$0.put(ji.f, new j(null, new Quaternionf().rotateY(1.5707964f), null, null));
        $$0.put(ji.e, new j(null, new Quaternionf().rotateY(-1.5707964f), null, null));
        $$0.put(ji.c, new j(null, new Quaternionf().rotateY((float)Math.PI), null, null));
        $$0.put(ji.b, new j(null, new Quaternionf().rotateX(-1.5707964f), null, null));
        $$0.put(ji.a, new j(null, new Quaternionf().rotateX(1.5707964f), null, null));
    });
    public static final Map<ji, j> b = ad.a(Maps.newEnumMap(ji.class), (? super T $$0) -> {
        for (ji $$1 : ji.values()) {
            $$0.put($$1, a.get($$1).b());
        }
    });

    public static j a(j $$0) {
        Matrix4f $$1 = new Matrix4f().translation(0.5f, 0.5f, 0.5f);
        $$1.mul((Matrix4fc)$$0.c());
        $$1.translate(-0.5f, -0.5f, -0.5f);
        return new j($$1);
    }

    public static j b(j $$0) {
        Matrix4f $$1 = new Matrix4f().translation(-0.5f, -0.5f, -0.5f);
        $$1.mul((Matrix4fc)$$0.c());
        $$1.translate(0.5f, 0.5f, 0.5f);
        return new j($$1);
    }

    public static j a(j $$0, ji $$1) {
        ji $$2 = ji.a($$0.c(), $$1);
        j $$3 = $$0.b();
        if ($$3 == null) {
            c.debug("Failed to invert transformation {}", (Object)$$0);
            return j.a();
        }
        j $$4 = b.get($$1).a($$3).a(a.get($$2));
        return jc.a($$4);
    }
}

