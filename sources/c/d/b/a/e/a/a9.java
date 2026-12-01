package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a9 implements Parcelable.Creator<z8> {
    @Override // android.os.Parcelable.Creator
    public final z8 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        String[] strArrS = null;
        String[] strArrS2 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 2) {
                strArrS = b.v.c.s(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                strArrS2 = b.v.c.s(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new z8(strR, strArrS, strArrS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ z8[] newArray(int i) {
        return new z8[i];
    }
}
