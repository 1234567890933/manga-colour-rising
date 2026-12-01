package c.d.b.a.f.b;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public final class a7 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e6 f9292b;

    public a7(e6 e6Var, f6 f6Var) {
        this.f9292b = e6Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Uri data;
        try {
            try {
                this.f9292b.l().n.a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent != null && (data = intent.getData()) != null && data.isHierarchical()) {
                    this.f9292b.f();
                    this.f9292b.n().v(new e7(this, bundle == null, data, w9.V(intent) ? "gs" : "auto", data.getQueryParameter("referrer")));
                }
            } catch (Exception e2) {
                this.f9292b.l().f.b("Throwable caught in onActivityCreated", e2);
            }
        } finally {
            this.f9292b.q().y(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        j7 j7VarQ = this.f9292b.q();
        synchronized (j7VarQ.l) {
            if (activity == j7VarQ.g) {
                j7VarQ.g = null;
            }
        }
        if (j7VarQ.f9757a.g.y().booleanValue()) {
            j7VarQ.f.remove(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        j7 j7VarQ = this.f9292b.q();
        if (j7VarQ.f9757a.g.j(r.v0)) {
            synchronized (j7VarQ.l) {
                j7VarQ.k = false;
                j7VarQ.h = true;
            }
        }
        long jC = j7VarQ.f9757a.n.c();
        if (!j7VarQ.f9757a.g.j(r.u0) || j7VarQ.f9757a.g.y().booleanValue()) {
            k7 k7VarE = j7VarQ.E(activity);
            j7VarQ.f9509d = j7VarQ.f9508c;
            j7VarQ.f9508c = null;
            j7VarQ.n().v(new q7(j7VarQ, k7VarE, jC));
        } else {
            j7VarQ.f9508c = null;
            j7VarQ.n().v(new n7(j7VarQ, jC));
        }
        y8 y8VarS = this.f9292b.s();
        y8VarS.n().v(new a9(y8VarS, y8VarS.f9757a.n.c()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        y8 y8VarS = this.f9292b.s();
        y8VarS.n().v(new x8(y8VarS, y8VarS.f9757a.n.c()));
        j7 j7VarQ = this.f9292b.q();
        if (j7VarQ.f9757a.g.j(r.v0)) {
            synchronized (j7VarQ.l) {
                j7VarQ.k = true;
                if (activity != j7VarQ.g) {
                    synchronized (j7VarQ.l) {
                        j7VarQ.g = activity;
                        j7VarQ.h = false;
                    }
                    if (j7VarQ.f9757a.g.j(r.u0) && j7VarQ.f9757a.g.y().booleanValue()) {
                        j7VarQ.i = null;
                        j7VarQ.n().v(new p7(j7VarQ));
                    }
                }
            }
        }
        if (j7VarQ.f9757a.g.j(r.u0) && !j7VarQ.f9757a.g.y().booleanValue()) {
            j7VarQ.f9508c = j7VarQ.i;
            j7VarQ.n().v(new o7(j7VarQ));
        } else {
            j7VarQ.z(activity, j7VarQ.E(activity), false);
            a aVarH = j7VarQ.h();
            aVarH.n().v(new c3(aVarH, aVarH.f9757a.n.c()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        k7 k7Var;
        j7 j7VarQ = this.f9292b.q();
        if (!j7VarQ.f9757a.g.y().booleanValue() || bundle == null || (k7Var = j7VarQ.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", k7Var.f9535c);
        bundle2.putString("name", k7Var.f9533a);
        bundle2.putString("referrer_name", k7Var.f9534b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
