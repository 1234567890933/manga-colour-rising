package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c9 implements Parcelable.Creator<b9> {
    @Override // android.os.Parcelable.Creator
    public final b9 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        int iR = 0;
        boolean zO2 = false;
        String strR = null;
        byte[] bArrO = null;
        String[] strArrS = null;
        String[] strArrS2 = null;
        long jS = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 2:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 3:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 4:
                    bArrO = b.v.c.o(parcel, i);
                    break;
                case 5:
                    strArrS = b.v.c.s(parcel, i);
                    break;
                case 6:
                    strArrS2 = b.v.c.s(parcel, i);
                    break;
                case 7:
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case '\b':
                    jS = b.v.c.S(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new b9(zO, strR, iR, bArrO, strArrS, strArrS2, zO2, jS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ b9[] newArray(int i) {
        return new b9[i];
    }
}
