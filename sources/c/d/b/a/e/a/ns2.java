package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ns2 implements Parcelable.Creator<ms2> {
    @Override // android.os.Parcelable.Creator
    public final ms2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        xr2 xr2Var = null;
        Bundle bundleN = null;
        long jS = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 2) {
                jS = b.v.c.S(parcel, i);
            } else if (c2 == 3) {
                xr2Var = (xr2) b.v.c.q(parcel, i, xr2.CREATOR);
            } else if (c2 != 4) {
                b.v.c.U(parcel, i);
            } else {
                bundleN = b.v.c.n(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new ms2(strR, jS, xr2Var, bundleN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ms2[] newArray(int i) {
        return new ms2[i];
    }
}
