package c.d.b.a.a.t;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator<a> {
    @Override // android.os.Parcelable.Creator
    public final a createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        IBinder iBinderQ = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 != 2) {
                b.v.c.U(parcel, i);
            } else {
                iBinderQ = b.v.c.Q(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new a(zO, iBinderQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ a[] newArray(int i) {
        return new a[i];
    }
}
