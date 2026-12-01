package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class l8 implements i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9055a;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9055a = q2Var.c("measurement.service.directly_maybe_log_error_events", false);
        q2Var.a("measurement.id.service.directly_maybe_log_error_events", 0L);
    }

    @Override // c.d.b.a.e.d.i8
    public final boolean a() {
        return f9055a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.i8
    public final boolean zza() {
        return true;
    }
}
