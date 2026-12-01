package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ls2 implements Parcelable.Creator<js2> {
    @Override // android.os.Parcelable.Creator
    public final js2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        int iR2 = 0;
        String strR = null;
        long jS = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                iR2 = b.v.c.R(parcel, i);
            } else if (c2 == 3) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 != 4) {
                b.v.c.U(parcel, i);
            } else {
                jS = b.v.c.S(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new js2(iR, iR2, strR, jS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ js2[] newArray(int i) {
        return new js2[i];
    }
}
