/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;

public class ub
implements uy {
    public static final Codec<ub> a = Codec.PASSTHROUGH.comapFlatMap($$0 -> {
        uy $$1 = (uy)$$0.convert((DynamicOps)up.a).getValue();
        if ($$1 instanceof ub) {
            ub $$2 = (ub)$$1;
            return DataResult.success((Object)($$2 == $$0.getValue() ? $$2.i() : $$2));
        }
        return DataResult.error(() -> "Not a compound tag: " + String.valueOf($$1));
    }, $$0 -> new Dynamic((DynamicOps)up.a, (Object)$$0.i()));
    private static final int c = 48;
    private static final int w = 32;
    public static final va<ub> b = new va.b<ub>(){

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public ub a(DataInput $$0, uk $$1) throws IOException {
            $$1.b();
            try {
                ub ub2 = 1.d($$0, $$1);
                return ub2;
            }
            finally {
                $$1.c();
            }
        }

        private static ub d(DataInput $$0, uk $$1) throws IOException {
            byte $$3;
            $$1.b(48L);
            HashMap $$2 = Maps.newHashMap();
            while (($$3 = $$0.readByte()) != 0) {
                uy $$5;
                String $$4 = 1.e($$0, $$1);
                if ($$2.put($$4, $$5 = ub.a(vb.a($$3), $$4, $$0, $$1)) != null) continue;
                $$1.b(36L);
            }
            return new ub($$2);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        public uv.b a(DataInput $$0, uv $$1, uk $$2) throws IOException {
            $$2.b();
            try {
                uv.b b2 = 1.c($$0, $$1, $$2);
                return b2;
            }
            finally {
                $$2.c();
            }
        }

        private static uv.b c(DataInput $$0, uv $$1, uk $$2) throws IOException {
            byte $$3;
            $$2.b(48L);
            block13: while (($$3 = $$0.readByte()) != 0) {
                va<?> $$4 = vb.a($$3);
                switch ($$1.a($$4)) {
                    case d: {
                        return uv.b.c;
                    }
                    case c: {
                        uw.a($$0);
                        $$4.b($$0, $$2);
                        break block13;
                    }
                    case b: {
                        uw.a($$0);
                        $$4.b($$0, $$2);
                        continue block13;
                    }
                    default: {
                        String $$5 = 1.e($$0, $$2);
                        switch ($$1.a($$4, $$5)) {
                            case d: {
                                return uv.b.c;
                            }
                            case c: {
                                $$4.b($$0, $$2);
                                break block13;
                            }
                            case b: {
                                $$4.b($$0, $$2);
                                continue block13;
                            }
                        }
                        $$2.b(36L);
                        switch ($$4.a($$0, $$1, $$2)) {
                            case c: {
                                return uv.b.c;
                            }
                        }
                        continue block13;
                    }
                }
            }
            if ($$3 != 0) {
                while (($$3 = $$0.readByte()) != 0) {
                    uw.a($$0);
                    vb.a($$3).b($$0, $$2);
                }
            }
            return $$1.b();
        }

        private static String e(DataInput $$0, uk $$1) throws IOException {
            String $$2 = $$0.readUTF();
            $$1.b(28L);
            $$1.a(2L, $$2.length());
            return $$2;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        public void b(DataInput $$0, uk $$1) throws IOException {
            $$1.b();
            try {
                byte $$2;
                while (($$2 = $$0.readByte()) != 0) {
                    uw.a($$0);
                    vb.a($$2).b($$0, $$1);
                }
            }
            finally {
                $$1.c();
            }
        }

        @Override
        public String a() {
            return "COMPOUND";
        }

        @Override
        public String b() {
            return "TAG_Compound";
        }

        @Override
        public /* synthetic */ uy c(DataInput dataInput, uk uk2) throws IOException {
            return this.a(dataInput, uk2);
        }
    };
    private final Map<String, uy> x;

    protected ub(Map<String, uy> $$0) {
        this.x = $$0;
    }

    public ub() {
        this(Maps.newHashMap());
    }

    @Override
    public void a(DataOutput $$0) throws IOException {
        for (String $$1 : this.x.keySet()) {
            uy $$2 = this.x.get($$1);
            ub.a($$1, $$2, $$0);
        }
        $$0.writeByte(0);
    }

    @Override
    public int a() {
        int $$0 = 48;
        for (Map.Entry<String, uy> $$1 : this.x.entrySet()) {
            $$0 += 28 + 2 * $$1.getKey().length();
            $$0 += 36;
            $$0 += $$1.getValue().a();
        }
        return $$0;
    }

    public Set<String> e() {
        return this.x.keySet();
    }

    @Override
    public byte b() {
        return 10;
    }

    public va<ub> c() {
        return b;
    }

    public int f() {
        return this.x.size();
    }

    @Nullable
    public uy a(String $$0, uy $$1) {
        return this.x.put($$0, $$1);
    }

    public void a(String $$0, byte $$1) {
        this.x.put($$0, tz.a($$1));
    }

    public void a(String $$0, short $$1) {
        this.x.put($$0, ut.a($$1));
    }

    public void a(String $$0, int $$1) {
        this.x.put($$0, ug.a($$1));
    }

    public void a(String $$0, long $$1) {
        this.x.put($$0, uj.a($$1));
    }

    public void a(String $$0, UUID $$1) {
        this.x.put($$0, uq.a($$1));
    }

    public UUID a(String $$0) {
        return uq.a(this.c($$0));
    }

    public boolean b(String $$0) {
        uy $$1 = this.c($$0);
        return $$1 != null && $$1.c() == uf.a && ((uf)$$1).g().length == 4;
    }

    public void a(String $$0, float $$1) {
        this.x.put($$0, ue.a($$1));
    }

    public void a(String $$0, double $$1) {
        this.x.put($$0, uc.a($$1));
    }

    public void a(String $$0, String $$1) {
        this.x.put($$0, uw.a($$1));
    }

    public void a(String $$0, byte[] $$1) {
        this.x.put($$0, new ty($$1));
    }

    public void a(String $$0, List<Byte> $$1) {
        this.x.put($$0, new ty($$1));
    }

    public void a(String $$0, int[] $$1) {
        this.x.put($$0, new uf($$1));
    }

    public void b(String $$0, List<Integer> $$1) {
        this.x.put($$0, new uf($$1));
    }

    public void a(String $$0, long[] $$1) {
        this.x.put($$0, new ui($$1));
    }

    public void c(String $$0, List<Long> $$1) {
        this.x.put($$0, new ui($$1));
    }

    public void a(String $$0, boolean $$1) {
        this.x.put($$0, tz.a($$1));
    }

    @Nullable
    public uy c(String $$0) {
        return this.x.get($$0);
    }

    public byte d(String $$0) {
        uy $$1 = this.x.get($$0);
        if ($$1 == null) {
            return 0;
        }
        return $$1.b();
    }

    public boolean e(String $$0) {
        return this.x.containsKey($$0);
    }

    public boolean b(String $$0, int $$1) {
        byte $$2 = this.d($$0);
        if ($$2 == $$1) {
            return true;
        }
        if ($$1 == 99) {
            return $$2 == 1 || $$2 == 2 || $$2 == 3 || $$2 == 4 || $$2 == 5 || $$2 == 6;
        }
        return false;
    }

    public byte f(String $$0) {
        try {
            if (this.b($$0, 99)) {
                return ((ur)this.x.get($$0)).i();
            }
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        return 0;
    }

    public short g(String $$0) {
        try {
            if (this.b($$0, 99)) {
                return ((ur)this.x.get($$0)).h();
            }
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        return 0;
    }

    public int h(String $$0) {
        try {
            if (this.b($$0, 99)) {
                return ((ur)this.x.get($$0)).g();
            }
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        return 0;
    }

    public long i(String $$0) {
        try {
            if (this.b($$0, 99)) {
                return ((ur)this.x.get($$0)).f();
            }
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        return 0L;
    }

    public float j(String $$0) {
        try {
            if (this.b($$0, 99)) {
                return ((ur)this.x.get($$0)).k();
            }
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        return 0.0f;
    }

    public double k(String $$0) {
        try {
            if (this.b($$0, 99)) {
                return ((ur)this.x.get($$0)).j();
            }
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        return 0.0;
    }

    public String l(String $$0) {
        try {
            if (this.b($$0, 8)) {
                return this.x.get($$0).s_();
            }
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        return "";
    }

    public byte[] m(String $$0) {
        try {
            if (this.b($$0, 7)) {
                return ((ty)this.x.get($$0)).e();
            }
        }
        catch (ClassCastException $$1) {
            throw new z(this.a($$0, ty.a, $$1));
        }
        return new byte[0];
    }

    public int[] n(String $$0) {
        try {
            if (this.b($$0, 11)) {
                return ((uf)this.x.get($$0)).g();
            }
        }
        catch (ClassCastException $$1) {
            throw new z(this.a($$0, uf.a, $$1));
        }
        return new int[0];
    }

    public long[] o(String $$0) {
        try {
            if (this.b($$0, 12)) {
                return ((ui)this.x.get($$0)).g();
            }
        }
        catch (ClassCastException $$1) {
            throw new z(this.a($$0, ui.a, $$1));
        }
        return new long[0];
    }

    public ub p(String $$0) {
        try {
            if (this.b($$0, 10)) {
                return (ub)this.x.get($$0);
            }
        }
        catch (ClassCastException $$1) {
            throw new z(this.a($$0, b, $$1));
        }
        return new ub();
    }

    public uh c(String $$0, int $$1) {
        try {
            if (this.d($$0) == 9) {
                uh $$2 = (uh)this.x.get($$0);
                if ($$2.isEmpty() || $$2.f() == $$1) {
                    return $$2;
                }
                return new uh();
            }
        }
        catch (ClassCastException $$3) {
            throw new z(this.a($$0, uh.a, $$3));
        }
        return new uh();
    }

    public boolean q(String $$0) {
        return this.f($$0) != 0;
    }

    public void r(String $$0) {
        this.x.remove($$0);
    }

    @Override
    public String toString() {
        return this.s_();
    }

    public boolean g() {
        return this.x.isEmpty();
    }

    private o a(String $$0, va<?> $$1, ClassCastException $$2) {
        o $$3 = o.a($$2, "Reading NBT data");
        p $$4 = $$3.a("Corrupt NBT tag", 1);
        $$4.a("Tag type found", () -> this.x.get($$0).c().a());
        $$4.a("Tag type expected", $$1::a);
        $$4.a("Tag name", $$0);
        return $$3;
    }

    protected ub h() {
        return new ub(new HashMap<String, uy>(this.x));
    }

    public ub i() {
        HashMap $$0 = Maps.newHashMap((Map)Maps.transformValues(this.x, uy::d));
        return new ub($$0);
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        return $$0 instanceof ub && Objects.equals(this.x, ((ub)$$0).x);
    }

    public int hashCode() {
        return this.x.hashCode();
    }

    private static void a(String $$0, uy $$1, DataOutput $$2) throws IOException {
        $$2.writeByte($$1.b());
        if ($$1.b() == 0) {
            return;
        }
        $$2.writeUTF($$0);
        $$1.a($$2);
    }

    static uy a(va<?> $$0, String $$1, DataInput $$2, uk $$3) {
        try {
            return $$0.c($$2, $$3);
        }
        catch (IOException $$4) {
            o $$5 = o.a($$4, "Loading NBT data");
            p $$6 = $$5.a("NBT Tag");
            $$6.a("Tag name", $$1);
            $$6.a("Tag type", $$0.a());
            throw new us($$5);
        }
    }

    public ub a(ub $$0) {
        for (String $$1 : $$0.x.keySet()) {
            uy $$2 = $$0.x.get($$1);
            if ($$2.b() == 10) {
                if (this.b($$1, 10)) {
                    ub $$3 = this.p($$1);
                    $$3.a((ub)$$2);
                    continue;
                }
                this.a($$1, $$2.d());
                continue;
            }
            this.a($$1, $$2.d());
        }
        return this;
    }

    @Override
    public void a(vc $$0) {
        $$0.a(this);
    }

    protected Set<Map.Entry<String, uy>> j() {
        return this.x.entrySet();
    }

    @Override
    public uv.b a(uv $$0) {
        block14: for (Map.Entry<String, uy> $$1 : this.x.entrySet()) {
            uy $$2 = $$1.getValue();
            va<?> $$3 = $$2.c();
            uv.a $$4 = $$0.a($$3);
            switch ($$4) {
                case d: {
                    return uv.b.c;
                }
                case c: {
                    return $$0.b();
                }
                case b: {
                    continue block14;
                }
            }
            $$4 = $$0.a($$3, $$1.getKey());
            switch ($$4) {
                case d: {
                    return uv.b.c;
                }
                case c: {
                    return $$0.b();
                }
                case b: {
                    continue block14;
                }
            }
            uv.b $$5 = $$2.a($$0);
            switch ($$5) {
                case c: {
                    return uv.b.c;
                }
                case b: {
                    return $$0.b();
                }
            }
        }
        return $$0.b();
    }

    @Override
    public /* synthetic */ uy d() {
        return this.i();
    }
}

