package c.d.b.a.b.i;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Parcelable.Creator<z> {
    @Override // android.os.Parcelable.Creator
    public final z createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        Bundle bundleN = null;
        c cVar = null;
        int iR = 0;
        c.d.b.a.b.c[] cVarArr = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                bundleN = b.v.c.n(parcel, i);
            } else if (c2 == 2) {
                cVarArr = (c.d.b.a.b.c[]) b.v.c.u(parcel, i, c.d.b.a.b.c.CREATOR);
            } else if (c2 == 3) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 != 4) {
                b.v.c.U(parcel, i);
            } else {
                cVar = (c) b.v.c.q(parcel, i, c.CREATOR);
            }
        }
        b.v.c.v(parcel, iX);
        return new z(bundleN, cVarArr, iR, cVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ z[] newArray(int i) {
        return new z[i];
    }
}
