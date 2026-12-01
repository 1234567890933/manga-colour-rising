package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ql implements Parcelable.Creator<pl> {
    @Override // android.os.Parcelable.Creator
    public final pl createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        String strR2 = null;
        hs2 hs2Var = null;
        ds2 ds2Var = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 2) {
                strR2 = b.v.c.r(parcel, i);
            } else if (c2 == 3) {
                hs2Var = (hs2) b.v.c.q(parcel, i, hs2.CREATOR);
            } else if (c2 != 4) {
                b.v.c.U(parcel, i);
            } else {
                ds2Var = (ds2) b.v.c.q(parcel, i, ds2.CREATOR);
            }
        }
        b.v.c.v(parcel, iX);
        return new pl(strR, strR2, hs2Var, ds2Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ pl[] newArray(int i) {
        return new pl[i];
    }
}
