package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class yh1 implements Parcelable.Creator<xh1> {
    @Override // android.os.Parcelable.Creator
    public final xh1 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        int iR2 = 0;
        int iR3 = 0;
        int iR4 = 0;
        int iR5 = 0;
        int iR6 = 0;
        String strR = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 2:
                    iR2 = b.v.c.R(parcel, i);
                    break;
                case 3:
                    iR3 = b.v.c.R(parcel, i);
                    break;
                case 4:
                    iR4 = b.v.c.R(parcel, i);
                    break;
                case 5:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 6:
                    iR5 = b.v.c.R(parcel, i);
                    break;
                case 7:
                    iR6 = b.v.c.R(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new xh1(iR, iR2, iR3, iR4, strR, iR5, iR6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ xh1[] newArray(int i) {
        return new xh1[i];
    }
}
