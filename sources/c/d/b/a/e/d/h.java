package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Parcelable.Creator<e> {
    @Override // android.os.Parcelable.Creator
    public final e createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        long jS = 0;
        long jS2 = 0;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        Bundle bundleN = null;
        boolean zO = false;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    jS = b.v.c.S(parcel, i);
                    break;
                case 2:
                    jS2 = b.v.c.S(parcel, i);
                    break;
                case 3:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 4:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 5:
                    strR2 = b.v.c.r(parcel, i);
                    break;
                case 6:
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case 7:
                    bundleN = b.v.c.n(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new e(jS, jS2, zO, strR, strR2, strR3, bundleN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ e[] newArray(int i) {
        return new e[i];
    }
}
