package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vf extends c.d.b.a.a.y.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c.d.b.a.a.y.b.AbstractC0079b> f7912a = new ArrayList();

    public vf(f5 f5Var) {
        try {
            f5Var.a();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
        try {
            for (l5 l5Var : f5Var.b()) {
                l5 l5VarD3 = l5Var instanceof IBinder ? y4.D3((IBinder) l5Var) : null;
                if (l5VarD3 != null) {
                    this.f7912a.add(new wf(l5VarD3));
                }
            }
        } catch (RemoteException e3) {
            b.v.c.p1("", e3);
        }
    }
}
