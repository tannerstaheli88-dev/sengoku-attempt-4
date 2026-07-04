/*
 * Decompiled with CFR 0.152.
 */
public interface exg {
    public static final exg a = ($$0, $$1) -> false;
    public static final exg b = ($$0, $$1) -> !$$0 && !$$1;
    public static final exg c = ($$0, $$1) -> $$1 && !$$0;
    public static final exg d = ($$0, $$1) -> !$$0;
    public static final exg e = ($$0, $$1) -> $$0 && !$$1;
    public static final exg f = ($$0, $$1) -> !$$1;
    public static final exg g = ($$0, $$1) -> $$0 != $$1;
    public static final exg h = ($$0, $$1) -> !$$0 || !$$1;
    public static final exg i = ($$0, $$1) -> $$0 && $$1;
    public static final exg j = ($$0, $$1) -> $$0 == $$1;
    public static final exg k = ($$0, $$1) -> $$1;
    public static final exg l = ($$0, $$1) -> !$$0 || $$1;
    public static final exg m = ($$0, $$1) -> $$0;
    public static final exg n = ($$0, $$1) -> $$0 || !$$1;
    public static final exg o = ($$0, $$1) -> $$0 || $$1;
    public static final exg p = ($$0, $$1) -> true;

    public boolean apply(boolean var1, boolean var2);
}

