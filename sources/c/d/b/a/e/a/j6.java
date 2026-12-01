package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class j6 extends tc2 implements l6 {
    public j6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
    }

    @Override // c.d.b.a.e.a.l6
    public final void V1(z5 z5Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, z5Var);
        J1(1, parcelX);
    }
}
