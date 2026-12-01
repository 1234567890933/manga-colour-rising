package c.d.b.a.f.b;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f9662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9663c;

    public p6(e6 e6Var, Bundle bundle) {
        this.f9663c = e6Var;
        this.f9662b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e6 e6Var = this.f9663c;
        Bundle bundle = this.f9662b;
        e6Var.b();
        e6Var.t();
        Objects.requireNonNull(bundle, "null reference");
        b.v.c.f(bundle.getString("name"));
        b.v.c.f(bundle.getString("origin"));
        Objects.requireNonNull(bundle.get("value"), "null reference");
        if (!e6Var.f9757a.d()) {
            e6Var.l().n.a("Conditional property not set since app measurement is disabled");
            return;
        }
        try {
            e6Var.p().y(new na(bundle.getString("app_id"), bundle.getString("origin"), new v9(bundle.getString("name"), bundle.getLong("triggered_timestamp"), bundle.get("value"), bundle.getString("origin")), bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), e6Var.f().B(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), bundle.getString("origin"), 0L, true, c.d.b.a.e.d.z7.a() && e6Var.f9757a.g.j(r.L0)), bundle.getLong("trigger_timeout"), e6Var.f().B(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), bundle.getString("origin"), 0L, true, c.d.b.a.e.d.z7.a() && e6Var.f9757a.g.j(r.L0)), bundle.getLong("time_to_live"), e6Var.f().B(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), 0L, true, c.d.b.a.e.d.z7.a() && e6Var.f9757a.g.j(r.L0))));
        } catch (IllegalArgumentException unused) {
        }
    }
}
