package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class v9 implements s9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9215a;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9215a = q2Var.c("measurement.client.sessions.check_on_reset_and_enable2", true);
        q2Var.c("measurement.client.sessions.check_on_startup", true);
        q2Var.c("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // c.d.b.a.e.d.s9
    public final boolean a() {
        return f9215a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.s9
    public final boolean zza() {
        return true;
    }
}
