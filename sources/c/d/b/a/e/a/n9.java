package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class n9 implements Parcelable.Creator<m9> {
    @Override // android.os.Parcelable.Creator
    public final m9 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        String strR = null;
        String strR2 = null;
        int iR = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 2) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 == 3) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 != 4) {
                b.v.c.U(parcel, i);
            } else {
                strR2 = b.v.c.r(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new m9(strR, zO, iR, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ m9[] newArray(int i) {
        return new m9[i];
    }
}
