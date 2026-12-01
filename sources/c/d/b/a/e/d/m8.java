package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class m8 implements n8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Long> f9068b;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9067a = q2Var.c("measurement.sdk.attribution.cache", true);
        f9068b = q2Var.a("measurement.sdk.attribution.cache.ttl", 604800000L);
    }

    @Override // c.d.b.a.e.d.n8
    public final long a() {
        return f9068b.d().longValue();
    }

    @Override // c.d.b.a.e.d.n8
    public final boolean zza() {
        return f9067a.d().booleanValue();
    }
}
