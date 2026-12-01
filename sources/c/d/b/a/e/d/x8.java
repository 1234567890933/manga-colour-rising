package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class x8 implements u8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f9236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2<Boolean> f9237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l2<Long> f9238d;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9235a = q2Var.c("measurement.client.consent_state_v1", false);
        f9236b = q2Var.c("measurement.client.3p_consent_state_v1", false);
        f9237c = q2Var.c("measurement.service.consent_state_v1_W36", false);
        q2Var.a("measurement.id.service.consent_state_v1_W36", 0L);
        f9238d = q2Var.a("measurement.service.storage_consent_support_version", 203590L);
    }

    @Override // c.d.b.a.e.d.u8
    public final boolean a() {
        return f9235a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.u8
    public final boolean b() {
        return f9236b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.u8
    public final long c() {
        return f9238d.d().longValue();
    }

    @Override // c.d.b.a.e.d.u8
    public final boolean e() {
        return f9237c.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.u8
    public final boolean zza() {
        return true;
    }
}
