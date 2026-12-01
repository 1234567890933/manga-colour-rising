package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class fp1 implements Parcelable.Creator<ep1> {
    @Override // android.os.Parcelable.Creator
    public final ep1 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        byte[] bArrO = null;
        int iR2 = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                bArrO = b.v.c.o(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                iR2 = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new ep1(iR, bArrO, iR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ep1[] newArray(int i) {
        return new ep1[i];
    }
}
