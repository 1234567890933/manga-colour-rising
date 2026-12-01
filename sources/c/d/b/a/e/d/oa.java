package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class oa implements pa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f9101b;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        q2Var.a("measurement.id.lifecycle.app_in_background_parameter", 0L);
        f9100a = q2Var.c("measurement.lifecycle.app_backgrounded_engagement", false);
        q2Var.c("measurement.lifecycle.app_backgrounded_tracking", true);
        f9101b = q2Var.c("measurement.lifecycle.app_in_background_parameter", false);
        q2Var.a("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // c.d.b.a.e.d.pa
    public final boolean a() {
        return f9101b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.pa
    public final boolean zza() {
        return f9100a.d().booleanValue();
    }
}
