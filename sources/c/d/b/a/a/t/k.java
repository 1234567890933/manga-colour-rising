package c.d.b.a.a.t;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator<f> {
    @Override // android.os.Parcelable.Creator
    public final f createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        IBinder iBinderQ = null;
        boolean zO = false;
        IBinder iBinderQ2 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 == 2) {
                iBinderQ = b.v.c.Q(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                iBinderQ2 = b.v.c.Q(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new f(zO, iBinderQ, iBinderQ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ f[] newArray(int i) {
        return new f[i];
    }
}
