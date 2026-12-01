package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c5 implements Parcelable.Creator<b5> {
    @Override // android.os.Parcelable.Creator
    public final b5 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        boolean zO = false;
        int iR2 = 0;
        boolean zO2 = false;
        int iR3 = 0;
        boolean zO3 = false;
        int iR4 = 0;
        d2 d2Var = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 2:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 3:
                    iR2 = b.v.c.R(parcel, i);
                    break;
                case 4:
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case 5:
                    iR3 = b.v.c.R(parcel, i);
                    break;
                case 6:
                    d2Var = (d2) b.v.c.q(parcel, i, d2.CREATOR);
                    break;
                case 7:
                    zO3 = b.v.c.O(parcel, i);
                    break;
                case '\b':
                    iR4 = b.v.c.R(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new b5(iR, zO, iR2, zO2, iR3, d2Var, zO3, iR4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ b5[] newArray(int i) {
        return new b5[i];
    }
}
