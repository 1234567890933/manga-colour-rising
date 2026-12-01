package c.d.b.a.f.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u9 implements Parcelable.Creator<v9> {
    @Override // android.os.Parcelable.Creator
    public final v9 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        Long lValueOf = null;
        Float fValueOf = null;
        String strR2 = null;
        String strR3 = null;
        Double dValueOf = null;
        int iR = 0;
        long jS = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 2:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 3:
                    jS = b.v.c.S(parcel, i);
                    break;
                case 4:
                    int iT = b.v.c.T(parcel, i);
                    if (iT != 0) {
                        b.v.c.L0(parcel, i, iT, 8);
                        lValueOf = Long.valueOf(parcel.readLong());
                    } else {
                        lValueOf = null;
                    }
                    break;
                case 5:
                    int iT2 = b.v.c.T(parcel, i);
                    if (iT2 != 0) {
                        b.v.c.L0(parcel, i, iT2, 4);
                        fValueOf = Float.valueOf(parcel.readFloat());
                    } else {
                        fValueOf = null;
                    }
                    break;
                case 6:
                    strR2 = b.v.c.r(parcel, i);
                    break;
                case 7:
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case '\b':
                    int iT3 = b.v.c.T(parcel, i);
                    if (iT3 != 0) {
                        b.v.c.L0(parcel, i, iT3, 8);
                        dValueOf = Double.valueOf(parcel.readDouble());
                    } else {
                        dValueOf = null;
                    }
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new v9(iR, strR, jS, lValueOf, fValueOf, strR2, strR3, dValueOf);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ v9[] newArray(int i) {
        return new v9[i];
    }
}
