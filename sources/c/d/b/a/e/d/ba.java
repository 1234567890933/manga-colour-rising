package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class ba implements y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f8905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f8906b;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f8905a = q2Var.c("measurement.collection.efficient_engagement_reporting_enabled_2", true);
        f8906b = q2Var.c("measurement.collection.redundant_engagement_removal_enabled", false);
        q2Var.a("measurement.id.collection.redundant_engagement_removal_enabled", 0L);
    }

    @Override // c.d.b.a.e.d.y9
    public final boolean a() {
        return f8906b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.y9
    public final boolean zza() {
        return f8905a.d().booleanValue();
    }
}
