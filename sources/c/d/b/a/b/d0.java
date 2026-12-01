package c.d.b.a.b;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Parcelable.Creator<c0> {
    @Override // android.os.Parcelable.Creator
    public final c0 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        String strR = null;
        IBinder iBinderQ = null;
        boolean zO2 = false;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 2) {
                iBinderQ = b.v.c.Q(parcel, i);
            } else if (c2 == 3) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 != 4) {
                b.v.c.U(parcel, i);
            } else {
                zO2 = b.v.c.O(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new c0(strR, iBinderQ, zO, zO2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ c0[] newArray(int i) {
        return new c0[i];
    }
}
