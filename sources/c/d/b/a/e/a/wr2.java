package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class wr2 implements Parcelable.Creator<vr2> {
    @Override // android.os.Parcelable.Creator
    public final vr2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        String strR2 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 != 2) {
                b.v.c.U(parcel, i);
            } else {
                strR2 = b.v.c.r(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new vr2(strR, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ vr2[] newArray(int i) {
        return new vr2[i];
    }
}
