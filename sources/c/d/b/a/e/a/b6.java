package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class b6 implements c.d.b.a.a.t.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z5 f3641a;

    public b6(z5 z5Var) {
        Context context;
        this.f3641a = z5Var;
        try {
            context = (Context) c.d.b.a.c.b.J1(z5Var.m());
        } catch (RemoteException | NullPointerException e2) {
            b.v.c.p1("", e2);
            context = null;
        }
        if (context != null) {
            try {
                this.f3641a.H(new c.d.b.a.c.b(new c.d.b.a.a.t.b(context)));
            } catch (RemoteException e3) {
                b.v.c.p1("", e3);
            }
        }
    }
}
