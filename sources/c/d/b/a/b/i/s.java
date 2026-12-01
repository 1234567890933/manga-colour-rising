package c.d.b.a.b.i;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator<j> {
    @Override // android.os.Parcelable.Creator
    public final j createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        boolean zO = false;
        boolean zO2 = false;
        int iR2 = 0;
        int iR3 = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 == 3) {
                zO2 = b.v.c.O(parcel, i);
            } else if (c2 == 4) {
                iR2 = b.v.c.R(parcel, i);
            } else if (c2 != 5) {
                b.v.c.U(parcel, i);
            } else {
                iR3 = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new j(iR, zO, zO2, iR2, iR3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ j[] newArray(int i) {
        return new j[i];
    }
}
