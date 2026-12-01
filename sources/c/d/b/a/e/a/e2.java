package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e2 implements Parcelable.Creator<d2> {
    @Override // android.os.Parcelable.Creator
    public final d2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        boolean zO2 = false;
        boolean zO3 = false;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 2) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 == 3) {
                zO2 = b.v.c.O(parcel, i);
            } else if (c2 != 4) {
                b.v.c.U(parcel, i);
            } else {
                zO3 = b.v.c.O(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new d2(zO, zO2, zO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ d2[] newArray(int i) {
        return new d2[i];
    }
}
