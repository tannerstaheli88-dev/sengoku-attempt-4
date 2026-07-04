/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Sets
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.Lifecycle
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;

public class erj
implements erk,
erl {
    private static final Logger f = LogUtils.getLogger();
    public static final String a = "LevelName";
    protected static final String b = "Player";
    protected static final String c = "WorldGenSettings";
    private dda g;
    private final dzw h;
    private final a i;
    private final Lifecycle j;
    private jd k;
    private float l;
    private long m;
    private long n;
    @Nullable
    private final ub o;
    private final int p;
    private int q;
    private boolean r;
    private int s;
    private boolean t;
    private int u;
    private boolean v;
    private boolean w;
    private dut.c x;
    private dxb.a y;
    @Nullable
    private ub z;
    private int A;
    private int B;
    @Nullable
    private UUID C;
    private final Set<String> D;
    private boolean E;
    private final Set<String> F;
    private final ewp<MinecraftServer> G;

    private erj(@Nullable ub $$0, boolean $$1, jd $$2, float $$3, long $$4, long $$5, int $$6, int $$7, int $$8, boolean $$9, int $$10, boolean $$11, boolean $$12, boolean $$13, dut.c $$14, int $$15, int $$16, @Nullable UUID $$17, Set<String> $$18, Set<String> $$19, ewp<MinecraftServer> $$20, @Nullable ub $$21, dxb.a $$22, dda $$23, dzw $$24, a $$25, Lifecycle $$26) {
        this.E = $$1;
        this.k = $$2;
        this.l = $$3;
        this.m = $$4;
        this.n = $$5;
        this.p = $$6;
        this.q = $$7;
        this.s = $$8;
        this.r = $$9;
        this.u = $$10;
        this.t = $$11;
        this.v = $$12;
        this.w = $$13;
        this.x = $$14;
        this.A = $$15;
        this.B = $$16;
        this.C = $$17;
        this.D = $$18;
        this.F = $$19;
        this.o = $$0;
        this.G = $$20;
        this.z = $$21;
        this.y = $$22;
        this.g = $$23;
        this.h = $$24;
        this.i = $$25;
        this.j = $$26;
    }

    public erj(dda $$0, dzw $$1, a $$2, Lifecycle $$3) {
        this(null, false, jd.c, 0.0f, 0L, 0L, 19133, 0, 0, false, 0, false, false, false, dut.d, 0, 0, null, Sets.newLinkedHashSet(), new HashSet<String>(), new ewp<MinecraftServer>(ewo.a), null, dxb.a.b, $$0.h(), $$1, $$2, $$3);
    }

    public static <T> erj a(Dynamic<T> $$02, dda $$1, a $$2, dzw $$3, Lifecycle $$4) {
        long $$5 = $$02.get("Time").asLong(0L);
        return new erj($$02.get(b).flatMap(arg_0 -> ub.a.parse(arg_0)).result().orElse(null), $$02.get("WasModded").asBoolean(false), new jd($$02.get("SpawnX").asInt(0), $$02.get("SpawnY").asInt(0), $$02.get("SpawnZ").asInt(0)), $$02.get("SpawnAngle").asFloat(0.0f), $$5, $$02.get("DayTime").asLong($$5), erh.a($$02).a(), $$02.get("clearWeatherTime").asInt(0), $$02.get("rainTime").asInt(0), $$02.get("raining").asBoolean(false), $$02.get("thunderTime").asInt(0), $$02.get("thundering").asBoolean(false), $$02.get("initialized").asBoolean(true), $$02.get("DifficultyLocked").asBoolean(false), dut.c.a($$02, dut.d), $$02.get("WanderingTraderSpawnDelay").asInt(0), $$02.get("WanderingTraderSpawnChance").asInt(0), $$02.get("WanderingTraderId").read(kg.a).result().orElse(null), $$02.get("ServerBrands").asStream().flatMap($$0 -> $$0.asString().result().stream()).collect(Collectors.toCollection(Sets::newLinkedHashSet)), $$02.get("removed_features").asStream().flatMap($$0 -> $$0.asString().result().stream()).collect(Collectors.toSet()), new ewp<MinecraftServer>(ewo.a, $$02.get("ScheduledEvents").asStream()), (ub)$$02.get("CustomBossEvents").orElseEmptyMap().getValue(), $$02.get("DragonFight").read(dxb.a.a).resultOrPartial(arg_0 -> ((Logger)f).error(arg_0)).orElse(dxb.a.b), $$1, $$3, $$2, $$4);
    }

    @Override
    public ub a(ka $$0, @Nullable ub $$1) {
        if ($$1 == null) {
            $$1 = this.o;
        }
        ub $$2 = new ub();
        this.a($$0, $$2, $$1);
        return $$2;
    }

    private void a(ka $$02, ub $$12, @Nullable ub $$2) {
        $$12.a("ServerBrands", erj.a(this.D));
        $$12.a("WasModded", this.E);
        if (!this.F.isEmpty()) {
            $$12.a("removed_features", erj.a(this.F));
        }
        ub $$3 = new ub();
        $$3.a("Name", ab.b().c());
        $$3.a("Id", ab.b().d().c());
        $$3.a("Snapshot", !ab.b().g());
        $$3.a("Series", ab.b().d().b());
        $$12.a("Version", $$3);
        uq.e($$12);
        akp<uy> $$4 = $$02.a(up.a);
        dzu.a($$4, this.h, $$02).resultOrPartial(ad.a("WorldGenSettings: ", arg_0 -> ((Logger)f).error(arg_0))).ifPresent($$1 -> $$12.a(c, (uy)$$1));
        $$12.a("GameType", this.g.b().a());
        $$12.a("SpawnX", this.k.u());
        $$12.a("SpawnY", this.k.v());
        $$12.a("SpawnZ", this.k.w());
        $$12.a("SpawnAngle", this.l);
        $$12.a("Time", this.m);
        $$12.a("DayTime", this.n);
        $$12.a("LastPlayed", ad.e());
        $$12.a(a, this.g.a());
        $$12.a("version", 19133);
        $$12.a("clearWeatherTime", this.q);
        $$12.a("rainTime", this.s);
        $$12.a("raining", this.r);
        $$12.a("thunderTime", this.u);
        $$12.a("thundering", this.t);
        $$12.a("hardcore", this.g.c());
        $$12.a("allowCommands", this.g.e());
        $$12.a("initialized", this.v);
        this.x.a($$12);
        $$12.a("Difficulty", (byte)this.g.d().a());
        $$12.a("DifficultyLocked", this.w);
        $$12.a("GameRules", this.g.f().a());
        $$12.a("DragonFight", (uy)dxb.a.a.encodeStart((DynamicOps)up.a, (Object)this.y).getOrThrow());
        if ($$2 != null) {
            $$12.a(b, $$2);
        }
        ddr.b.encodeStart((DynamicOps)up.a, (Object)this.g.g()).ifSuccess($$1 -> $$12.a((ub)$$1)).ifError($$0 -> f.warn("Failed to encode configuration {}", (Object)$$0.message()));
        if (this.z != null) {
            $$12.a("CustomBossEvents", this.z);
        }
        $$12.a("ScheduledEvents", this.G.b());
        $$12.a("WanderingTraderSpawnDelay", this.A);
        $$12.a("WanderingTraderSpawnChance", this.B);
        if (this.C != null) {
            $$12.a("WanderingTraderId", this.C);
        }
    }

    private static uh a(Set<String> $$0) {
        uh $$1 = new uh();
        $$0.stream().map(uw::a).forEach($$1::add);
        return $$1;
    }

    @Override
    public jd a() {
        return this.k;
    }

    @Override
    public float b() {
        return this.l;
    }

    @Override
    public long c() {
        return this.m;
    }

    @Override
    public long d() {
        return this.n;
    }

    @Override
    @Nullable
    public ub w() {
        return this.o;
    }

    @Override
    public void a(long $$0) {
        this.m = $$0;
    }

    @Override
    public void b(long $$0) {
        this.n = $$0;
    }

    @Override
    public void a(jd $$0, float $$1) {
        this.k = $$0.j();
        this.l = $$1;
    }

    @Override
    public String e() {
        return this.g.a();
    }

    @Override
    public int x() {
        return this.p;
    }

    @Override
    public int f() {
        return this.q;
    }

    @Override
    public void a(int $$0) {
        this.q = $$0;
    }

    @Override
    public boolean g() {
        return this.t;
    }

    @Override
    public void a(boolean $$0) {
        this.t = $$0;
    }

    @Override
    public int h() {
        return this.u;
    }

    @Override
    public void b(int $$0) {
        this.u = $$0;
    }

    @Override
    public boolean i() {
        return this.r;
    }

    @Override
    public void b(boolean $$0) {
        this.r = $$0;
    }

    @Override
    public int j() {
        return this.s;
    }

    @Override
    public void c(int $$0) {
        this.s = $$0;
    }

    @Override
    public dct k() {
        return this.g.b();
    }

    @Override
    public void a(dct $$0) {
        this.g = this.g.a($$0);
    }

    @Override
    public boolean l() {
        return this.g.c();
    }

    @Override
    public boolean m() {
        return this.g.e();
    }

    @Override
    public boolean n() {
        return this.v;
    }

    @Override
    public void c(boolean $$0) {
        this.v = $$0;
    }

    @Override
    public dcs o() {
        return this.g.f();
    }

    @Override
    public dut.c p() {
        return this.x;
    }

    @Override
    public void a(dut.c $$0) {
        this.x = $$0;
    }

    @Override
    public bqo q() {
        return this.g.d();
    }

    @Override
    public void a(bqo $$0) {
        this.g = this.g.a($$0);
    }

    @Override
    public boolean r() {
        return this.w;
    }

    @Override
    public void d(boolean $$0) {
        this.w = $$0;
    }

    @Override
    public ewp<MinecraftServer> s() {
        return this.G;
    }

    @Override
    public void a(p $$0, dcy $$1) {
        erk.super.a($$0, $$1);
        erl.super.a($$0);
    }

    @Override
    public dzw y() {
        return this.h;
    }

    @Override
    public boolean z() {
        return this.i == erj$a.b;
    }

    @Override
    public boolean A() {
        return this.i == erj$a.c;
    }

    @Override
    public Lifecycle B() {
        return this.j;
    }

    @Override
    public dxb.a C() {
        return this.y;
    }

    @Override
    public void a(dxb.a $$0) {
        this.y = $$0;
    }

    @Override
    public ddr D() {
        return this.g.g();
    }

    @Override
    public void a(ddr $$0) {
        this.g = this.g.a($$0);
    }

    @Override
    @Nullable
    public ub E() {
        return this.z;
    }

    @Override
    public void a(@Nullable ub $$0) {
        this.z = $$0;
    }

    @Override
    public int t() {
        return this.A;
    }

    @Override
    public void d(int $$0) {
        this.A = $$0;
    }

    @Override
    public int u() {
        return this.B;
    }

    @Override
    public void e(int $$0) {
        this.B = $$0;
    }

    @Override
    @Nullable
    public UUID v() {
        return this.C;
    }

    @Override
    public void a(UUID $$0) {
        this.C = $$0;
    }

    @Override
    public void a(String $$0, boolean $$1) {
        this.D.add($$0);
        this.E |= $$1;
    }

    @Override
    public boolean F() {
        return this.E;
    }

    @Override
    public Set<String> G() {
        return ImmutableSet.copyOf(this.D);
    }

    @Override
    public Set<String> H() {
        return Set.copyOf(this.F);
    }

    @Override
    public erk I() {
        return this;
    }

    @Override
    public dda J() {
        return this.g.h();
    }

    @Deprecated
    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            d = erj$a.a();
        }
    }
}

