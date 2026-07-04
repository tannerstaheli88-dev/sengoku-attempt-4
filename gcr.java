/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import com.mojang.blaze3d.systems.RenderSystem;
import javax.annotation.Nullable;

public interface gcr {
    public static final gcr a = new gcr(){

        @Override
        public fbd a(fbk $$0, gqm $$1) {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(true);
            RenderSystem.setShaderTexture(0, gqk.e);
            return $$0.a(fbn.c.h, fbg.d);
        }

        public String toString() {
            return "TERRAIN_SHEET";
        }
    };
    public static final gcr b = new gcr(){

        @Override
        public fbd a(fbk $$0, gqm $$1) {
            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.setShader(ges::s);
            RenderSystem.setShaderTexture(0, gqk.f);
            return $$0.a(fbn.c.h, fbg.d);
        }

        public String toString() {
            return "PARTICLE_SHEET_OPAQUE";
        }
    };
    public static final gcr c = new gcr(){

        @Override
        public fbd a(fbk $$0, gqm $$1) {
            RenderSystem.depthMask(true);
            RenderSystem.setShaderTexture(0, gqk.f);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            return $$0.a(fbn.c.h, fbg.d);
        }

        public String toString() {
            return "PARTICLE_SHEET_TRANSLUCENT";
        }
    };
    public static final gcr d = new gcr(){

        @Override
        public fbd a(fbk $$0, gqm $$1) {
            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.setShaderTexture(0, gqk.f);
            return $$0.a(fbn.c.h, fbg.d);
        }

        public String toString() {
            return "PARTICLE_SHEET_LIT";
        }
    };
    public static final gcr e = new gcr(){

        @Override
        public fbd a(fbk $$0, gqm $$1) {
            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            return $$0.a(fbn.c.h, fbg.d);
        }

        public String toString() {
            return "CUSTOM";
        }
    };
    public static final gcr f = new gcr(){

        @Override
        @Nullable
        public fbd a(fbk $$0, gqm $$1) {
            return null;
        }

        public String toString() {
            return "NO_RENDER";
        }
    };

    @Nullable
    public fbd a(fbk var1, gqm var2);
}

