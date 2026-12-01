package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class a8 implements b8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f8892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f8893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2<Boolean> f8894c;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f8892a = q2Var.c("measurement.client.ad_impression", true);
        f8893b = q2Var.c("measurement.service.separate_public_internal_event_blacklisting", true);
        f8894c = q2Var.c("measurement.service.ad_impression", true);
        q2Var.a("measurement.id.service.ad_impression", 0L);
    }

    @Override // c.d.b.a.e.d.b8
    public final boolean a() {
        return f8892a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.b8
    public final boolean b() {
        return f8893b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.b8
    public final boolean e() {
        return f8894c.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.b8
    public final boolean zza() {
        return true;
    }
}
