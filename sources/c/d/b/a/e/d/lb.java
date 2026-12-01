package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class lb implements ib {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9058a;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9058a = q2Var.c("measurement.service.ssaid_removal", true);
        q2Var.a("measurement.id.ssaid_removal", 0L);
    }

    @Override // c.d.b.a.e.d.ib
    public final boolean a() {
        return f9058a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.ib
    public final boolean zza() {
        return true;
    }
}
