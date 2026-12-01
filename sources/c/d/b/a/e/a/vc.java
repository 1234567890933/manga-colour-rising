package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class vc extends tc2 implements xc {
    public vc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    @Override // c.d.b.a.e.a.xc
    public final ue E(String str) {
        ue seVar;
        Parcel parcelX = X();
        parcelX.writeString(str);
        Parcel parcelH0 = h0(3, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        int i = te.f7467b;
        if (strongBinder == null) {
            seVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
            seVar = iInterfaceQueryLocalInterface instanceof ue ? (ue) iInterfaceQueryLocalInterface : new se(strongBinder);
        }
        parcelH0.recycle();
        return seVar;
    }

    @Override // c.d.b.a.e.a.xc
    public final boolean i0(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        Parcel parcelH0 = h0(4, parcelX);
        ClassLoader classLoader = vc2.f7895a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.xc
    public final ad t(String str) {
        ad ycVar;
        Parcel parcelX = X();
        parcelX.writeString(str);
        Parcel parcelH0 = h0(1, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            ycVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            ycVar = iInterfaceQueryLocalInterface instanceof ad ? (ad) iInterfaceQueryLocalInterface : new yc(strongBinder);
        }
        parcelH0.recycle();
        return ycVar;
    }

    @Override // c.d.b.a.e.a.xc
    public final boolean w(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        Parcel parcelH0 = h0(2, parcelX);
        ClassLoader classLoader = vc2.f7895a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }
}
