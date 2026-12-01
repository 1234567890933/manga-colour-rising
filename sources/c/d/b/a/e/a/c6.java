package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class c6 extends tc2 implements d6 {
    public c6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
    }

    @Override // c.d.b.a.e.a.d6
    public final void h1(u5 u5Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, u5Var);
        J1(1, parcelX);
    }
}
