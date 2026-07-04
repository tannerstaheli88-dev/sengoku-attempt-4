/*
 * Decompiled with CFR 0.152.
 */
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface so {
    public int a() default 100;

    public String b() default "defaultBatch";

    public boolean c() default false;

    public int d() default 0;

    public boolean e() default true;

    public boolean f() default false;

    public String g() default "";

    public long h() default 0L;

    public int i() default 1;

    public int j() default 1;
}

