package c.d.b.a.f.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator<p> {
    @Override // android.os.Parcelable.Creator
    public final p createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        o oVar = null;
        String strR2 = null;
        long jS = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 2) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 3) {
                oVar = (o) b.v.c.q(parcel, i, o.CREATOR);
            } else if (c2 == 4) {
                strR2 = b.v.c.r(parcel, i);
            } else if (c2 != 5) {
                b.v.c.U(parcel, i);
            } else {
                jS = b.v.c.S(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new p(strR, oVar, strR2, jS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ p[] newArray(int i) {
        return new p[i];
    }
}
