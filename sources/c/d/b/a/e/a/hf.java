package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class hf implements Parcelable.Creator<gf> {
    @Override // android.os.Parcelable.Creator
    public final gf createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        int iR2 = 0;
        int iR3 = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                iR2 = b.v.c.R(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                iR3 = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new gf(iR, iR2, iR3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ gf[] newArray(int i) {
        return new gf[i];
    }
}
