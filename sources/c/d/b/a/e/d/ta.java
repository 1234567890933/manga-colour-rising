package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class ta implements qa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f9189b;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9188a = q2Var.c("measurement.sdk.screen.manual_screen_view_logging", true);
        f9189b = q2Var.c("measurement.sdk.screen.disabling_automatic_reporting", true);
    }

    @Override // c.d.b.a.e.d.qa
    public final boolean a() {
        return f9188a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.qa
    public final boolean b() {
        return f9189b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.qa
    public final boolean zza() {
        return true;
    }
}
