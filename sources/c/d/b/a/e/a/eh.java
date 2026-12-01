package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class eh implements Parcelable.Creator<dh> {
    @Override // android.os.Parcelable.Creator
    public final dh createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        IBinder iBinderQ = null;
        IBinder iBinderQ2 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iBinderQ = b.v.c.Q(parcel, i);
            } else if (c2 != 2) {
                b.v.c.U(parcel, i);
            } else {
                iBinderQ2 = b.v.c.Q(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new dh(iBinderQ, iBinderQ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ dh[] newArray(int i) {
        return new dh[i];
    }
}
