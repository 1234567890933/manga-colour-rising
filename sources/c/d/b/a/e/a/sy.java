package c.d.b.a.e.a;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class sy extends tm2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ry f7376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f7377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yb1 f7378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7379e = false;

    public sy(ry ryVar, t tVar, yb1 yb1Var) {
        this.f7376b = ryVar;
        this.f7377c = tVar;
        this.f7378d = yb1Var;
    }

    @Override // c.d.b.a.e.a.vm2
    public final void F0(boolean z) {
        this.f7379e = z;
    }

    @Override // c.d.b.a.e.a.vm2
    public final void L2(ym2 ym2Var) {
    }

    @Override // c.d.b.a.e.a.vm2
    public final void S0(v0 v0Var) {
        b.v.c.e("setOnPaidEventListener must be called on the main UI thread.");
        yb1 yb1Var = this.f7378d;
        if (yb1Var != null) {
            yb1Var.h.set(v0Var);
        }
    }

    @Override // c.d.b.a.e.a.vm2
    public final t c() {
        return this.f7377c;
    }

    @Override // c.d.b.a.e.a.vm2
    public final x0 g() {
        if (((Boolean) ct2.j.f.a(w2.i4)).booleanValue()) {
            return this.f7376b.f;
        }
        return null;
    }

    @Override // c.d.b.a.e.a.vm2
    public final void x1(c.d.b.a.c.a aVar, an2 an2Var) {
        try {
            this.f7378d.f8530e.set(an2Var);
            this.f7376b.c((Activity) c.d.b.a.c.b.J1(aVar), an2Var, this.f7379e);
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
