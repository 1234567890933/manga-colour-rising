package c.d.b.a.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable.Creator<c> {
    @Override // android.os.Parcelable.Creator
    public final c createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        int iR = 0;
        long jS = -1;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 2) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                jS = b.v.c.S(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new c(strR, iR, jS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ c[] newArray(int i) {
        return new c[i];
    }
}
