/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntArraySet
 *  it.unimi.dsi.fastutil.ints.IntCollection
 *  it.unimi.dsi.fastutil.ints.IntOpenHashSet
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  javax.annotation.Nullable
 *  org.lwjgl.system.MemoryStack
 *  org.lwjgl.system.MemoryUtil
 *  org.lwjgl.util.freetype.FT_Bitmap
 *  org.lwjgl.util.freetype.FT_Face
 *  org.lwjgl.util.freetype.FT_GlyphSlot
 *  org.lwjgl.util.freetype.FT_Vector
 *  org.lwjgl.util.freetype.FreeType
 */
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntCollection;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Bitmap;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FT_GlyphSlot;
import org.lwjgl.util.freetype.FT_Vector;
import org.lwjgl.util.freetype.FreeType;

public class ezp
implements ezm {
    @Nullable
    private ByteBuffer b;
    @Nullable
    private FT_Face c;
    final float d;
    private final IntSet e = new IntArraySet();

    public ezp(ByteBuffer $$0, FT_Face $$1, float $$2, float $$3, float $$4, float $$5, String $$6) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$3;
        $$6.codePoints().forEach(arg_0 -> ((IntSet)this.e).add(arg_0));
        int $$7 = Math.round($$2 * $$3);
        FreeType.FT_Set_Pixel_Sizes((FT_Face)$$1, (int)$$7, (int)$$7);
        float $$8 = $$4 * $$3;
        float $$9 = -$$5 * $$3;
        try (MemoryStack $$10 = MemoryStack.stackPush();){
            FT_Vector $$11 = fln.a(FT_Vector.malloc((MemoryStack)$$10), $$8, $$9);
            FreeType.FT_Set_Transform((FT_Face)$$1, null, (FT_Vector)$$11);
        }
    }

    @Override
    @Nullable
    public ezl a(int $$0) {
        FT_Face $$1 = this.b();
        if (this.e.contains($$0)) {
            return null;
        }
        int $$2 = FreeType.FT_Get_Char_Index((FT_Face)$$1, (long)$$0);
        if ($$2 == 0) {
            return null;
        }
        fln.a(FreeType.FT_Load_Glyph((FT_Face)$$1, (int)$$2, (int)0x400008), "Loading glyph");
        FT_GlyphSlot $$3 = Objects.requireNonNull($$1.glyph(), "Glyph not initialized");
        float $$4 = fln.a($$3.advance());
        FT_Bitmap $$5 = $$3.bitmap();
        int $$6 = $$3.bitmap_left();
        int $$7 = $$3.bitmap_top();
        int $$8 = $$5.width();
        int $$9 = $$5.rows();
        if ($$8 <= 0 || $$9 <= 0) {
            return () -> $$4 / this.d;
        }
        return new a($$6, $$7, $$8, $$9, $$4, $$2);
    }

    FT_Face b() {
        if (this.b == null || this.c == null) {
            throw new IllegalStateException("Provider already closed");
        }
        return this.c;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void close() {
        if (this.c != null) {
            Object object = fln.a;
            synchronized (object) {
                fln.b(FreeType.FT_Done_Face((FT_Face)this.c), "Deleting face");
            }
            this.c = null;
        }
        MemoryUtil.memFree((Buffer)this.b);
        this.b = null;
    }

    @Override
    public IntSet a() {
        FT_Face $$0 = this.b();
        IntOpenHashSet $$1 = new IntOpenHashSet();
        try (MemoryStack $$2 = MemoryStack.stackPush();){
            IntBuffer $$3 = $$2.mallocInt(1);
            long $$4 = FreeType.FT_Get_First_Char((FT_Face)$$0, (IntBuffer)$$3);
            while ($$3.get(0) != 0) {
                $$1.add((int)$$4);
                $$4 = FreeType.FT_Get_Next_Char((FT_Face)$$0, (long)$$4, (IntBuffer)$$3);
            }
        }
        $$1.removeAll((IntCollection)this.e);
        return $$1;
    }

    class a
    implements ezl {
        final int b;
        final int c;
        final float d;
        final float e;
        private final float f;
        final int g;

        a(float $$0, float $$1, int $$2, int $$3, float $$4, int $$5) {
            this.b = $$2;
            this.c = $$3;
            this.f = $$4 / ezp.this.d;
            this.d = $$0 / ezp.this.d;
            this.e = $$1 / ezp.this.d;
            this.g = $$5;
        }

        @Override
        public float getAdvance() {
            return this.f;
        }

        @Override
        public flh bake(Function<ezn, flh> $$0) {
            return $$0.apply(new ezn(){

                @Override
                public int a() {
                    return a.this.b;
                }

                @Override
                public int b() {
                    return a.this.c;
                }

                @Override
                public float d() {
                    return ezp.this.d;
                }

                @Override
                public float i() {
                    return a.this.d;
                }

                @Override
                public float j() {
                    return a.this.e;
                }

                @Override
                public void a(int $$0, int $$1) {
                    faj $$3 = new faj(faj.a.d, a.this.b, a.this.c, false);
                    FT_Face $$2 = ezp.this.b();
                    if ($$3.a($$2, a.this.g)) {
                        $$3.a(0, $$0, $$1, 0, 0, a.this.b, a.this.c, false, true);
                    } else {
                        $$3.close();
                    }
                }

                @Override
                public boolean c() {
                    return false;
                }
            });
        }
    }
}

