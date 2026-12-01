package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b2 implements Parcelable.Creator<a2> {
    @Override // android.os.Parcelable.Creator
    public final a2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            if (((char) i) != 15) {
                b.v.c.U(parcel, i);
            } else {
                strR = b.v.c.r(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new a2(strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ a2[] newArray(int i) {
        return new a2[i];
    }
}
