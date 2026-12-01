package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class um implements Parcelable.Creator<tm> {
    @Override // android.os.Parcelable.Creator
    public final tm createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        int iR2 = 0;
        boolean zO = false;
        boolean zO2 = false;
        String strR = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 2) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 3) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 4) {
                iR2 = b.v.c.R(parcel, i);
            } else if (c2 == 5) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 != 6) {
                b.v.c.U(parcel, i);
            } else {
                zO2 = b.v.c.O(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new tm(strR, iR, iR2, zO, zO2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ tm[] newArray(int i) {
        return new tm[i];
    }
}
