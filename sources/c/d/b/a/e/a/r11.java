package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class r11 extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x21 f6992b;

    public r11(Context context, ct ctVar, lg1 lg1Var, ue0 ue0Var, g gVar) {
        a31 a31Var = new a31(ue0Var, ctVar.e());
        a31Var.f3401b.f5963b.set(gVar);
        this.f6992b = new x21(new k31(ctVar, context, a31Var, lg1Var), lg1Var.f5847c);
    }

    @Override // c.d.b.a.e.a.m
    public final void T(ds2 ds2Var) {
        this.f6992b.a(ds2Var, 1);
    }

    @Override // c.d.b.a.e.a.m
    public final synchronized String d() {
        String strC;
        x21 x21Var = this.f6992b;
        synchronized (x21Var) {
            strC = null;
            try {
                x0 x0Var = x21Var.f8289c;
                if (x0Var != null) {
                    strC = x0Var.c();
                }
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
        return strC;
    }

    @Override // c.d.b.a.e.a.m
    public final synchronized void d1(ds2 ds2Var, int i) {
        this.f6992b.a(ds2Var, i);
    }

    @Override // c.d.b.a.e.a.m
    public final synchronized String f() {
        String strC;
        x21 x21Var = this.f6992b;
        synchronized (x21Var) {
            strC = null;
            try {
                x0 x0Var = x21Var.f8289c;
                if (x0Var != null) {
                    strC = x0Var.c();
                }
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
        return strC;
    }

    @Override // c.d.b.a.e.a.m
    public final synchronized boolean g() {
        boolean zA;
        x21 x21Var = this.f6992b;
        synchronized (x21Var) {
            zA = x21Var.f8287a.a();
        }
        return zA;
    }
}
