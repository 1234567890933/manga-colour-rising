package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class cs2 extends c.d.b.a.c.c<u> {
    public cs2() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    @Override // c.d.b.a.c.c
    public final /* bridge */ /* synthetic */ u a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        return iInterfaceQueryLocalInterface instanceof u ? (u) iInterfaceQueryLocalInterface : new u(iBinder);
    }

    public final t c(Context context, hs2 hs2Var, String str, xc xcVar, int i) {
        try {
            IBinder iBinderP1 = b(context).P1(new c.d.b.a.c.b(context), hs2Var, str, xcVar, 210402000, i);
            if (iBinderP1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderP1.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            return iInterfaceQueryLocalInterface instanceof t ? (t) iInterfaceQueryLocalInterface : new r(iBinderP1);
        } catch (RemoteException | c.d.b.a.c.c.a e2) {
            b.v.c.k1("Could not create remote AdManager.", e2);
            return null;
        }
    }
}
