package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class k9 implements l9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9040a;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9040a = q2Var.c("measurement.sdk.referrer.delayed_install_referrer_api", false);
        q2Var.a("measurement.id.sdk.referrer.delayed_install_referrer_api", 0L);
    }

    @Override // c.d.b.a.e.d.l9
    public final boolean a() {
        return f9040a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.l9
    public final boolean zza() {
        return true;
    }
}
