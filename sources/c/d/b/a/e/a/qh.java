package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class qh extends tc2 implements sh {
    public qh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // c.d.b.a.e.a.sh
    public final void A2(String str, wh whVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        vc2.d(parcelX, whVar);
        J1(7, parcelX);
    }

    @Override // c.d.b.a.e.a.sh
    public final void W0(xh xhVar, wh whVar) {
        Parcel parcelX = X();
        vc2.b(parcelX, xhVar);
        vc2.d(parcelX, whVar);
        J1(4, parcelX);
    }

    @Override // c.d.b.a.e.a.sh
    public final void k1(xh xhVar, wh whVar) {
        Parcel parcelX = X();
        vc2.b(parcelX, xhVar);
        vc2.d(parcelX, whVar);
        J1(6, parcelX);
    }

    @Override // c.d.b.a.e.a.sh
    public final void x0(xh xhVar, wh whVar) {
        Parcel parcelX = X();
        vc2.b(parcelX, xhVar);
        vc2.d(parcelX, whVar);
        J1(5, parcelX);
    }
}
