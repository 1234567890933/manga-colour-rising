package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class sf1 extends oi {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kf1 f7265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bf1 f7266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ig1 f7267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    public mj0 f7268e;

    @GuardedBy("this")
    public boolean f = false;

    public sf1(kf1 kf1Var, bf1 bf1Var, ig1 ig1Var) {
        this.f7265b = kf1Var;
        this.f7266c = bf1Var;
        this.f7267d = ig1Var;
    }

    public final synchronized void D(c.d.b.a.c.a aVar) {
        b.v.c.e("pause must be called on the main UI thread.");
        if (this.f7268e != null) {
            this.f7268e.f8274c.M0(aVar == null ? null : (Context) c.d.b.a.c.b.J1(aVar));
        }
    }

    public final synchronized void D3(c.d.b.a.c.a aVar) {
        b.v.c.e("destroy must be called on the main UI thread.");
        Context context = null;
        this.f7266c.f3697c.set(null);
        if (this.f7268e != null) {
            if (aVar != null) {
                context = (Context) c.d.b.a.c.b.J1(aVar);
            }
            this.f7268e.f8274c.O0(context);
        }
    }

    public final Bundle E3() {
        Bundle bundle;
        b.v.c.e("getAdMetadata can only be called from the UI thread.");
        mj0 mj0Var = this.f7268e;
        if (mj0Var == null) {
            return new Bundle();
        }
        k60 k60Var = mj0Var.n;
        synchronized (k60Var) {
            bundle = new Bundle(k60Var.f5564c);
        }
        return bundle;
    }

    public final synchronized void F3(c.d.b.a.c.a aVar) {
        b.v.c.e("showAd must be called on the main UI thread.");
        if (this.f7268e != null) {
            Activity activity = null;
            if (aVar != null) {
                Object objJ1 = c.d.b.a.c.b.J1(aVar);
                if (objJ1 instanceof Activity) {
                    activity = (Activity) objJ1;
                }
            }
            this.f7268e.c(this.f, activity);
        }
    }

    public final synchronized void G3(String str) {
        b.v.c.e("#008 Must be called on the main UI thread.: setCustomData");
        this.f7267d.f5184b = str;
    }

    public final synchronized void H3(boolean z) {
        b.v.c.e("setImmersiveMode must be called on the main UI thread.");
        this.f = z;
    }

    public final synchronized void M1(c.d.b.a.c.a aVar) {
        b.v.c.e("resume must be called on the main UI thread.");
        if (this.f7268e != null) {
            this.f7268e.f8274c.N0(aVar == null ? null : (Context) c.d.b.a.c.b.J1(aVar));
        }
    }

    public final synchronized boolean P() {
        mj0 mj0Var;
        mj0Var = this.f7268e;
        return (mj0Var == null || mj0Var.o.f6991c.get()) ? false : true;
    }

    public final synchronized x0 o() {
        if (!((Boolean) ct2.j.f.a(w2.i4)).booleanValue()) {
            return null;
        }
        mj0 mj0Var = this.f7268e;
        if (mj0Var == null) {
            return null;
        }
        return mj0Var.f;
    }
}
