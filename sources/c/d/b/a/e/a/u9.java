package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u9 implements Parcelable.Creator<t9> {
    @Override // android.os.Parcelable.Creator
    public final t9 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        Bundle bundleN = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 != 2) {
                b.v.c.U(parcel, i);
            } else {
                bundleN = b.v.c.n(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new t9(strR, bundleN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ t9[] newArray(int i) {
        return new t9[i];
    }
}
