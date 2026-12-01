package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class dp1 implements Parcelable.Creator<cp1> {
    @Override // android.os.Parcelable.Creator
    public final cp1 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        String strR2 = null;
        int iR = 0;
        int iR2 = 0;
        int iR3 = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                iR2 = b.v.c.R(parcel, i);
            } else if (c2 == 3) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 4) {
                strR2 = b.v.c.r(parcel, i);
            } else if (c2 != 5) {
                b.v.c.U(parcel, i);
            } else {
                iR3 = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new cp1(iR, iR2, iR3, strR, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ cp1[] newArray(int i) {
        return new cp1[i];
    }
}
