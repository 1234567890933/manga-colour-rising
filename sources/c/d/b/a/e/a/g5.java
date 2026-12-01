package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f5 f4700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c.d.b.a.a.t.c> f4701b = new ArrayList();

    public g5(f5 f5Var) {
        IBinder iBinder;
        this.f4700a = f5Var;
        try {
            f5Var.a();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
        try {
            for (l5 l5Var : f5Var.b()) {
                l5 k5Var = null;
                if ((l5Var instanceof IBinder) && (iBinder = (IBinder) l5Var) != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    k5Var = iInterfaceQueryLocalInterface instanceof l5 ? (l5) iInterfaceQueryLocalInterface : new k5(iBinder);
                }
                if (k5Var != null) {
                    this.f4701b.add(new m5(k5Var));
                }
            }
        } catch (RemoteException e3) {
            b.v.c.p1("", e3);
        }
    }
}
