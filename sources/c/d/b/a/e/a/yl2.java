package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public final class yl2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f8578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f8579c;
    public Runnable i;
    public long k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8580d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8581e = true;
    public boolean f = false;

    @GuardedBy("lock")
    public final List<am2> g = new ArrayList();

    @GuardedBy("lock")
    public final List<nm2> h = new ArrayList();
    public boolean j = false;

    public final void a(Activity activity) {
        synchronized (this.f8580d) {
            if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                this.f8578b = activity;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.f8580d) {
            try {
                Activity activity2 = this.f8578b;
                if (activity2 != null) {
                    if (activity2.equals(activity)) {
                        this.f8578b = null;
                    }
                    Iterator<nm2> it = this.h.iterator();
                    while (it.hasNext()) {
                        try {
                            if (it.next().zza()) {
                                it.remove();
                            }
                        } catch (Exception e2) {
                            am amVar = c.d.b.a.a.v.u.B.g;
                            ih.c(amVar.f3527e, amVar.f).a(e2, "AppActivityTracker.ActivityListener.onActivityDestroyed");
                            b.v.c.p1("", e2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        a(activity);
        synchronized (this.f8580d) {
            try {
                Iterator<nm2> it = this.h.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().a();
                    } catch (Exception e2) {
                        am amVar = c.d.b.a.a.v.u.B.g;
                        ih.c(amVar.f3527e, amVar.f).a(e2, "AppActivityTracker.ActivityListener.onActivityPaused");
                        b.v.c.p1("", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f = true;
        Runnable runnable = this.i;
        if (runnable != null) {
            c.d.b.a.a.v.b.g1.i.removeCallbacks(runnable);
        }
        op1 op1Var = c.d.b.a.a.v.b.g1.i;
        xl2 xl2Var = new xl2(this);
        this.i = xl2Var;
        op1Var.postDelayed(xl2Var, this.k);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        a(activity);
        this.f = false;
        boolean z = !this.f8581e;
        this.f8581e = true;
        Runnable runnable = this.i;
        if (runnable != null) {
            c.d.b.a.a.v.b.g1.i.removeCallbacks(runnable);
        }
        synchronized (this.f8580d) {
            try {
                Iterator<nm2> it = this.h.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().b();
                    } catch (Exception e2) {
                        am amVar = c.d.b.a.a.v.u.B.g;
                        ih.c(amVar.f3527e, amVar.f).a(e2, "AppActivityTracker.ActivityListener.onActivityResumed");
                        b.v.c.p1("", e2);
                    }
                }
                if (z) {
                    Iterator<am2> it2 = this.g.iterator();
                    while (it2.hasNext()) {
                        try {
                            it2.next().a(true);
                        } catch (Exception e3) {
                            b.v.c.p1("", e3);
                        }
                    }
                } else {
                    b.v.c.h1("App is still foreground.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
