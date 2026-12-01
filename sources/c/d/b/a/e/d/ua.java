package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class ua implements va {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Long> f9205a;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        q2Var.a("measurement.id.max_bundles_per_iteration", 0L);
        f9205a = q2Var.a("measurement.max_bundles_per_iteration", 2L);
    }

    @Override // c.d.b.a.e.d.va
    public final long zza() {
        return f9205a.d().longValue();
    }
}
