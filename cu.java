/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class cu {
    public static final ct.a<cl> a = cu.a("damage", cl.a);
    public static final ct.a<cn.a> b = cu.a("enchantments", cn.a.a);
    public static final ct.a<cn.b> c = cu.a("stored_enchantments", cn.b.a);
    public static final ct.a<cr> d = cu.a("potion_contents", cr.a);
    public static final ct.a<ck> e = cu.a("custom_data", ck.a);
    public static final ct.a<cj> f = cu.a("container", cj.a);
    public static final ct.a<ci> g = cu.a("bundle_contents", ci.a);
    public static final ct.a<co> h = cu.a("firework_explosion", co.a);
    public static final ct.a<cp> i = cu.a("fireworks", cp.a);
    public static final ct.a<cx> j = cu.a("writable_book_content", cx.a);
    public static final ct.a<cy> k = cu.a("written_book_content", cy.a);
    public static final ct.a<ch> l = cu.a("attribute_modifiers", ch.a);
    public static final ct.a<cv> m = cu.a("trim", cv.a);
    public static final ct.a<cq> n = cu.a("jukebox_playable", cq.a);

    private static <T extends ct> ct.a<T> a(String $$0, Codec<T> $$1) {
        return jz.a(lt.as, $$0, new ct.a<T>($$1));
    }

    public static ct.a<?> a(jz<ct.a<?>> $$0) {
        return a;
    }
}

