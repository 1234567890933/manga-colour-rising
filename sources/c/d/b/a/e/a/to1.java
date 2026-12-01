package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class to1 implements Parcelable.Creator<so1> {
    @Override // android.os.Parcelable.Creator
    public final so1 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        int iR = 0;
        String strR2 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                strR2 = b.v.c.r(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new so1(iR, strR, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ so1[] newArray(int i) {
        return new so1[i];
    }
}
