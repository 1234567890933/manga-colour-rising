package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class na implements ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f9084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2<Boolean> f9085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l2<Boolean> f9086d;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        f9083a = q2Var.c("measurement.sdk.collection.enable_extend_user_property_size", true);
        f9084b = q2Var.c("measurement.sdk.collection.last_deep_link_referrer2", true);
        f9085c = q2Var.c("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        f9086d = q2Var.c("measurement.sdk.collection.last_gclid_from_referrer2", false);
        q2Var.a("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // c.d.b.a.e.d.ka
    public final boolean a() {
        return f9084b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.ka
    public final boolean b() {
        return f9085c.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.ka
    public final boolean e() {
        return f9086d.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.ka
    public final boolean zza() {
        return f9083a.d().booleanValue();
    }
}
