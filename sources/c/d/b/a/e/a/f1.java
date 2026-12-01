package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class f1 implements Parcelable.Creator<e1> {
    @Override // android.os.Parcelable.Creator
    public final e1 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            if (((char) i) != 2) {
                b.v.c.U(parcel, i);
            } else {
                iR = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new e1(iR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ e1[] newArray(int i) {
        return new e1[i];
    }
}
