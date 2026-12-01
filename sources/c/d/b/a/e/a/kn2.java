package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class kn2 implements Parcelable.Creator<jn2> {
    @Override // android.os.Parcelable.Creator
    public final jn2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        int iR = 0;
        long jS = 0;
        long jS2 = 0;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        Bundle bundleN = null;
        String strR5 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 3:
                    jS = b.v.c.S(parcel, i);
                    break;
                case 4:
                    strR2 = b.v.c.r(parcel, i);
                    break;
                case 5:
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case 6:
                    strR4 = b.v.c.r(parcel, i);
                    break;
                case 7:
                    bundleN = b.v.c.n(parcel, i);
                    break;
                case '\b':
                    zO = b.v.c.O(parcel, i);
                    break;
                case '\t':
                    jS2 = b.v.c.S(parcel, i);
                    break;
                case '\n':
                    strR5 = b.v.c.r(parcel, i);
                    break;
                case 11:
                    iR = b.v.c.R(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new jn2(strR, jS, strR2, strR3, strR4, bundleN, zO, jS2, strR5, iR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ jn2[] newArray(int i) {
        return new jn2[i];
    }
}
