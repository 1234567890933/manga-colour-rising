package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class ia implements ja {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f9012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2<Boolean> f9013c;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9011a = q2Var.c("measurement.client.global_params", true);
        f9012b = q2Var.c("measurement.service.global_params_in_payload", true);
        f9013c = q2Var.c("measurement.service.global_params", true);
        q2Var.a("measurement.id.service.global_params", 0L);
    }

    @Override // c.d.b.a.e.d.ja
    public final boolean a() {
        return f9011a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.ja
    public final boolean b() {
        return f9012b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.ja
    public final boolean e() {
        return f9013c.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.ja
    public final boolean zza() {
        return true;
    }
}
