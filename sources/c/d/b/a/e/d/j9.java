package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class j9 implements g9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2<Boolean> f9028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2<Boolean> f9029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2<Boolean> f9030c;

    static {
        q2 q2Var = new q2(i2.a("com.google.android.gms.measurement"));
        q2Var.c("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f9028a = q2Var.c("measurement.audience.refresh_event_count_filters_timestamp", false);
        f9029b = q2Var.c("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f9030c = q2Var.c("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // c.d.b.a.e.d.g9
    public final boolean a() {
        return f9028a.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.g9
    public final boolean b() {
        return f9029b.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.g9
    public final boolean e() {
        return f9030c.d().booleanValue();
    }

    @Override // c.d.b.a.e.d.g9
    public final boolean zza() {
        return true;
    }
}
