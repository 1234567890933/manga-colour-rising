package c.d.b.a.f.b;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f9704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9705c;

    public r6(e6 e6Var, Bundle bundle) {
        this.f9705c = e6Var;
        this.f9704b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e6 e6Var = this.f9705c;
        Bundle bundle = this.f9704b;
        e6Var.b();
        e6Var.t();
        Objects.requireNonNull(bundle, "null reference");
        b.v.c.f(bundle.getString("name"));
        if (!e6Var.f9757a.d()) {
            e6Var.l().n.a("Conditional property not cleared since app measurement is disabled");
        } else {
            try {
                e6Var.p().y(new na(bundle.getString("app_id"), bundle.getString("origin"), new v9(bundle.getString("name"), 0L, null, null), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), e6Var.f().B(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), bundle.getLong("creation_timestamp"), true, c.d.b.a.e.d.z7.a() && e6Var.f9757a.g.j(r.L0))));
            } catch (IllegalArgumentException unused) {
            }
        }
    }
}
