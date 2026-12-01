package c.d.b.a.b;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Parcelable.Creator<y> {
    @Override // android.os.Parcelable.Creator
    public final y createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        IBinder iBinderQ = null;
        boolean zO = false;
        boolean zO2 = false;
        boolean zO3 = false;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 2) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 == 3) {
                zO2 = b.v.c.O(parcel, i);
            } else if (c2 == 4) {
                iBinderQ = b.v.c.Q(parcel, i);
            } else if (c2 != 5) {
                b.v.c.U(parcel, i);
            } else {
                zO3 = b.v.c.O(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new y(strR, zO, zO2, iBinderQ, zO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ y[] newArray(int i) {
        return new y[i];
    }
}
