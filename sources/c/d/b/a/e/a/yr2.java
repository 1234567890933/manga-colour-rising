package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class yr2 implements Parcelable.Creator<xr2> {
    @Override // android.os.Parcelable.Creator
    public final xr2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        String strR2 = null;
        xr2 xr2Var = null;
        IBinder iBinderQ = null;
        int iR = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 3) {
                strR2 = b.v.c.r(parcel, i);
            } else if (c2 == 4) {
                xr2Var = (xr2) b.v.c.q(parcel, i, xr2.CREATOR);
            } else if (c2 != 5) {
                b.v.c.U(parcel, i);
            } else {
                iBinderQ = b.v.c.Q(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new xr2(iR, strR, strR2, xr2Var, iBinderQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ xr2[] newArray(int i) {
        return new xr2[i];
    }
}
