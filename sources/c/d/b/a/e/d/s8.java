package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class s8 implements t8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f9172b;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9171a = q2Var.c("measurement.service.configurable_service_limits", true);
        f9172b = q2Var.c("measurement.client.configurable_service_limits", true);
        q2Var.a("measurement.id.service.configurable_service_limits", 0L);
    }

    @Override // c.d.b.a.e.d.t8
    public final boolean a() {
        return f9171a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.t8
    public final boolean b() {
        return f9172b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.t8
    public final boolean zza() {
        return true;
    }
}
