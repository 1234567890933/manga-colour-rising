package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class ab implements bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f8897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Double> f8898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2<Long> f8899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l2<Long> f8900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l2<String> f8901e;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f8897a = q2Var.c("measurement.test.boolean_flag", false);
        Object obj = l2.g;
        f8898b = new o2(q2Var, "measurement.test.double_flag", Double.valueOf(-3.0d));
        f8899c = q2Var.a("measurement.test.int_flag", -2L);
        f8900d = q2Var.a("measurement.test.long_flag", -1L);
        f8901e = q2Var.b("measurement.test.string_flag", "---");
    }

    @Override // c.d.b.a.e.d.bb
    public final double a() {
        return f8898b.d().doubleValue();
    }

    @Override // c.d.b.a.e.d.bb
    public final long b() {
        return f8899c.d().longValue();
    }

    @Override // c.d.b.a.e.d.bb
    public final String c() {
        return f8901e.d();
    }

    @Override // c.d.b.a.e.d.bb
    public final long e() {
        return f8900d.d().longValue();
    }

    @Override // c.d.b.a.e.d.bb
    public final boolean zza() {
        return f8897a.d().booleanValue();
    }
}
