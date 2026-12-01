package c.d.b.a.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Parcelable.Creator<a0> {
    @Override // android.os.Parcelable.Creator
    public final a0 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        String strR = null;
        int iR = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 == 2) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                iR = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new a0(zO, strR, iR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ a0[] newArray(int i) {
        return new a0[i];
    }
}
