package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class n extends tc2 implements p {
    public n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // c.d.b.a.e.a.p
    public final void C1(g gVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, gVar);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.a.p
    public final void O2(r6 r6Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, r6Var);
        J1(10, parcelX);
    }

    @Override // c.d.b.a.e.a.p
    public final void X1(String str, l6 l6Var, i6 i6Var) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        vc2.d(parcelX, l6Var);
        vc2.d(parcelX, i6Var);
        J1(5, parcelX);
    }

    @Override // c.d.b.a.e.a.p
    public final m c() {
        m kVar;
        Parcel parcelH0 = h0(1, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            kVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            kVar = iInterfaceQueryLocalInterface instanceof m ? (m) iInterfaceQueryLocalInterface : new k(strongBinder);
        }
        parcelH0.recycle();
        return kVar;
    }

    @Override // c.d.b.a.e.a.p
    public final void r3(b5 b5Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, b5Var);
        J1(6, parcelX);
    }
}
