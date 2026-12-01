package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class w9 implements Parcelable.Creator<v9> {
    @Override // android.os.Parcelable.Creator
    public final v9 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        int iR2 = 0;
        String strR = null;
        int iR3 = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR3 = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 3) {
                iR2 = b.v.c.R(parcel, i);
            } else if (c2 != 1000) {
                b.v.c.U(parcel, i);
            } else {
                iR = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new v9(iR, iR3, strR, iR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ v9[] newArray(int i) {
        return new v9[i];
    }
}
