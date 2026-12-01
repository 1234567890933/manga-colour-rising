package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b7 extends c.d.b.a.a.t.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a7 f3645a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m5 f3647c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c.d.b.a.a.t.c> f3646b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.b.a.a.q f3648d = new c.d.b.a.a.q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<Object> f3649e = new ArrayList();

    public b7(a7 a7Var) {
        l5 k5Var;
        IBinder iBinder;
        this.f3645a = a7Var;
        m5 m5Var = null;
        try {
            List listD = a7Var.d();
            if (listD != null) {
                for (Object obj : listD) {
                    if (!(obj instanceof IBinder) || (iBinder = (IBinder) obj) == null) {
                        k5Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        k5Var = iInterfaceQueryLocalInterface instanceof l5 ? (l5) iInterfaceQueryLocalInterface : new k5(iBinder);
                    }
                    if (k5Var != null) {
                        this.f3646b.add(new m5(k5Var));
                    }
                }
            }
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
        try {
            List listV = this.f3645a.v();
            if (listV != null) {
                for (Object obj2 : listV) {
                    l0 l0VarD3 = obj2 instanceof IBinder ? m1.D3((IBinder) obj2) : null;
                    if (l0VarD3 != null) {
                        this.f3649e.add(new m0(l0VarD3));
                    }
                }
            }
        } catch (RemoteException e3) {
            b.v.c.p1("", e3);
        }
        try {
            l5 l5VarF = this.f3645a.f();
            if (l5VarF != null) {
                m5Var = new m5(l5VarF);
            }
        } catch (RemoteException e4) {
            b.v.c.p1("", e4);
        }
        this.f3647c = m5Var;
        try {
            if (this.f3645a.l() != null) {
                new g5(this.f3645a.l());
            }
        } catch (RemoteException e5) {
            b.v.c.p1("", e5);
        }
    }
}
