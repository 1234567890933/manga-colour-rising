package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class is2 implements Parcelable.Creator<hs2> {
    @Override // android.os.Parcelable.Creator
    public final hs2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        hs2[] hs2VarArr = null;
        int iR = 0;
        int iR2 = 0;
        boolean zO = false;
        int iR3 = 0;
        int iR4 = 0;
        boolean zO2 = false;
        boolean zO3 = false;
        boolean zO4 = false;
        boolean zO5 = false;
        boolean zO6 = false;
        boolean zO7 = false;
        boolean zO8 = false;
        boolean zO9 = false;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 3:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 4:
                    iR2 = b.v.c.R(parcel, i);
                    break;
                case 5:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 6:
                    iR3 = b.v.c.R(parcel, i);
                    break;
                case 7:
                    iR4 = b.v.c.R(parcel, i);
                    break;
                case '\b':
                    hs2VarArr = (hs2[]) b.v.c.u(parcel, i, hs2.CREATOR);
                    break;
                case '\t':
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case '\n':
                    zO3 = b.v.c.O(parcel, i);
                    break;
                case 11:
                    zO4 = b.v.c.O(parcel, i);
                    break;
                case '\f':
                    zO5 = b.v.c.O(parcel, i);
                    break;
                case '\r':
                    zO6 = b.v.c.O(parcel, i);
                    break;
                case 14:
                    zO7 = b.v.c.O(parcel, i);
                    break;
                case 15:
                    zO8 = b.v.c.O(parcel, i);
                    break;
                case 16:
                    zO9 = b.v.c.O(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new hs2(strR, iR, iR2, zO, iR3, iR4, hs2VarArr, zO2, zO3, zO4, zO5, zO6, zO7, zO8, zO9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ hs2[] newArray(int i) {
        return new hs2[i];
    }
}
