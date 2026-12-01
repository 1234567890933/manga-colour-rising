package c.d.b.a.e.a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class tl2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f7516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<Application.ActivityLifecycleCallbacks> f7517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7518d = false;

    public tl2(Application application, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.f7517c = new WeakReference<>(activityLifecycleCallbacks);
        this.f7516b = application;
    }

    public final void a(sl2 sl2Var) {
        try {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.f7517c.get();
            if (activityLifecycleCallbacks != null) {
                sl2Var.a(activityLifecycleCallbacks);
            } else {
                if (this.f7518d) {
                    return;
                }
                this.f7516b.unregisterActivityLifecycleCallbacks(this);
                this.f7518d = true;
            }
        } catch (Exception e2) {
            b.v.c.p1("Error while dispatching lifecycle callback.", e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        a(new ll2(activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        a(new rl2(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        a(new ol2(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        a(new nl2(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        a(new ql2(activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        a(new ml2(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        a(new pl2(activity));
    }
}
