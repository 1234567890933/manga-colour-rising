package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class of1 extends bj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kf1 f6467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bf1 f6468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ig1 f6470e;
    public final Context f;

    @GuardedBy("this")
    public mj0 g;

    @GuardedBy("this")
    public boolean h = ((Boolean) ct2.j.f.a(w2.p0)).booleanValue();

    public of1(String str, kf1 kf1Var, Context context, bf1 bf1Var, ig1 ig1Var) {
        this.f6469d = str;
        this.f6467b = kf1Var;
        this.f6468c = bf1Var;
        this.f6470e = ig1Var;
        this.f = context;
    }

    public final synchronized void D3(ds2 ds2Var, hj hjVar) {
        H3(ds2Var, hjVar, 2);
    }

    public final synchronized void E3(ds2 ds2Var, hj hjVar) {
        H3(ds2Var, hjVar, 3);
    }

    public final synchronized void F3(c.d.b.a.c.a aVar, boolean z) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        if (this.g == null) {
            b.v.c.t1("Rewarded can not be shown before loaded");
            this.f6468c.b0(b.v.c.d1(9, null, null));
        } else {
            this.g.c(z, (Activity) c.d.b.a.c.b.J1(aVar));
        }
    }

    public final synchronized void G3(boolean z) {
        b.v.c.e("setImmersiveMode must be called on the main UI thread.");
        this.h = z;
    }

    public final synchronized void H3(ds2 ds2Var, hj hjVar, int i) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        this.f6468c.f3698d.set(hjVar);
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        if (c.d.b.a.a.v.b.g1.h(this.f) && ds2Var.t == null) {
            b.v.c.n1("Failed to load the ad because app ID is missing.");
            this.f6468c.Q(b.v.c.d1(4, null, null));
            return;
        }
        if (this.g != null) {
            return;
        }
        df1 df1Var = new df1();
        kf1 kf1Var = this.f6467b;
        kf1Var.g.o.f3884a = i;
        kf1Var.b(ds2Var, this.f6469d, df1Var, new nf1(this));
    }
}
