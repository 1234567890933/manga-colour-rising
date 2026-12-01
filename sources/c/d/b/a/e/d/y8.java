package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class y8 implements z8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9254a;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9254a = q2Var.c("measurement.sdk.dynamite.allow_remote_dynamite3", true);
        q2Var.c("measurement.collection.init_params_control_enabled", true);
        q2Var.c("measurement.sdk.dynamite.use_dynamite3", true);
        q2Var.a("measurement.id.sdk.dynamite.use_dynamite", 0L);
    }

    @Override // c.d.b.a.e.d.z8
    public final boolean zza() {
        return f9254a.d().booleanValue();
    }
}
