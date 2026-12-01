package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class qo1 implements Parcelable.Creator<po1> {
    @Override // android.os.Parcelable.Creator
    public final po1 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        byte[] bArrO = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 != 2) {
                b.v.c.U(parcel, i);
            } else {
                bArrO = b.v.c.o(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new po1(iR, bArrO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ po1[] newArray(int i) {
        return new po1[i];
    }
}
