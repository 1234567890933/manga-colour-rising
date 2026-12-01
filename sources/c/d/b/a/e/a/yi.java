package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class yi implements Parcelable.Creator<wi> {
    @Override // android.os.Parcelable.Creator
    public final wi createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        int iR = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 2) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                iR = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new wi(strR, iR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ wi[] newArray(int i) {
        return new wi[i];
    }
}
