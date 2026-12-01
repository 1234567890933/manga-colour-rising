package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class hn2 implements Parcelable.Creator<gn2> {
    @Override // android.os.Parcelable.Creator
    public final gn2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        boolean zO2 = false;
        boolean zO3 = false;
        ParcelFileDescriptor parcelFileDescriptor = null;
        long jS = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) b.v.c.q(parcel, i, ParcelFileDescriptor.CREATOR);
            } else if (c2 == 3) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 == 4) {
                zO2 = b.v.c.O(parcel, i);
            } else if (c2 == 5) {
                jS = b.v.c.S(parcel, i);
            } else if (c2 != 6) {
                b.v.c.U(parcel, i);
            } else {
                zO3 = b.v.c.O(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new gn2(parcelFileDescriptor, zO, zO2, jS, zO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ gn2[] newArray(int i) {
        return new gn2[i];
    }
}
