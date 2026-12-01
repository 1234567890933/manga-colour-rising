package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class g8 implements h8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f8984a;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f8984a = q2Var.c("measurement.androidId.delete_feature", true);
        q2Var.c("measurement.log_androidId_enabled", false);
    }

    @Override // c.d.b.a.e.d.h8
    public final boolean zza() {
        return f8984a.d().booleanValue();
    }
}
