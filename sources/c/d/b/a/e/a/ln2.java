package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ln2 extends tc2 implements IInterface {
    public ln2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final gn2 P1(jn2 jn2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, jn2Var);
        Parcel parcelH0 = h0(1, parcelX);
        gn2 gn2Var = (gn2) vc2.a(parcelH0, gn2.CREATOR);
        parcelH0.recycle();
        return gn2Var;
    }

    public final gn2 T1(jn2 jn2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, jn2Var);
        Parcel parcelH0 = h0(2, parcelX);
        gn2 gn2Var = (gn2) vc2.a(parcelH0, gn2.CREATOR);
        parcelH0.recycle();
        return gn2Var;
    }
}
