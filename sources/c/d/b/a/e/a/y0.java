package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends tc2 implements a1 {
    public y0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController");
    }

    @Override // c.d.b.a.e.a.a1
    public final void b2(d1 d1Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, d1Var);
        J1(8, parcelX);
    }

    @Override // c.d.b.a.e.a.a1
    public final float h() {
        throw null;
    }

    @Override // c.d.b.a.e.a.a1
    public final float j() {
        throw null;
    }

    @Override // c.d.b.a.e.a.a1
    public final float m() {
        throw null;
    }

    @Override // c.d.b.a.e.a.a1
    public final d1 u() {
        d1 b1Var;
        Parcel parcelH0 = h0(11, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            b1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            b1Var = iInterfaceQueryLocalInterface instanceof d1 ? (d1) iInterfaceQueryLocalInterface : new b1(strongBinder);
        }
        parcelH0.recycle();
        return b1Var;
    }
}
