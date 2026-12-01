package c.d.b.a.e.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class bm2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3754a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("activityTrackerLock")
    public yl2 f3755b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("activityTrackerLock")
    public boolean f3756c = false;

    public final void a(Context context) {
        synchronized (this.f3754a) {
            if (!this.f3756c) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application == null) {
                    b.v.c.t1("Can not cast Context to Application");
                    return;
                }
                if (this.f3755b == null) {
                    this.f3755b = new yl2();
                }
                yl2 yl2Var = this.f3755b;
                if (!yl2Var.j) {
                    application.registerActivityLifecycleCallbacks(yl2Var);
                    if (context instanceof Activity) {
                        yl2Var.a((Activity) context);
                    }
                    yl2Var.f8579c = application;
                    yl2Var.k = ((Long) ct2.j.f.a(w2.y0)).longValue();
                    yl2Var.j = true;
                }
                this.f3756c = true;
            }
        }
    }

    public final void b(am2 am2Var) {
        synchronized (this.f3754a) {
            if (this.f3755b == null) {
                this.f3755b = new yl2();
            }
            yl2 yl2Var = this.f3755b;
            synchronized (yl2Var.f8580d) {
                yl2Var.g.add(am2Var);
            }
        }
    }

    public final void c(am2 am2Var) {
        synchronized (this.f3754a) {
            yl2 yl2Var = this.f3755b;
            if (yl2Var == null) {
                return;
            }
            synchronized (yl2Var.f8580d) {
                yl2Var.g.remove(am2Var);
            }
        }
    }

    public final Activity d() {
        synchronized (this.f3754a) {
            try {
                yl2 yl2Var = this.f3755b;
                if (yl2Var == null) {
                    return null;
                }
                return yl2Var.f8578b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Context e() {
        synchronized (this.f3754a) {
            try {
                yl2 yl2Var = this.f3755b;
                if (yl2Var == null) {
                    return null;
                }
                return yl2Var.f8579c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
