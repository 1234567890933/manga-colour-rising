package c.d.b.a.f.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ma implements Parcelable.Creator<na> {
    @Override // android.os.Parcelable.Creator
    public final na createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        long jS = 0;
        long jS2 = 0;
        long jS3 = 0;
        String strR = null;
        String strR2 = null;
        v9 v9Var = null;
        String strR3 = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        boolean zO = false;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 3:
                    strR2 = b.v.c.r(parcel, i);
                    break;
                case 4:
                    v9Var = (v9) b.v.c.q(parcel, i, v9.CREATOR);
                    break;
                case 5:
                    jS = b.v.c.S(parcel, i);
                    break;
                case 6:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 7:
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case '\b':
                    pVar = (p) b.v.c.q(parcel, i, p.CREATOR);
                    break;
                case '\t':
                    jS2 = b.v.c.S(parcel, i);
                    break;
                case '\n':
                    pVar2 = (p) b.v.c.q(parcel, i, p.CREATOR);
                    break;
                case 11:
                    jS3 = b.v.c.S(parcel, i);
                    break;
                case '\f':
                    pVar3 = (p) b.v.c.q(parcel, i, p.CREATOR);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new na(strR, strR2, v9Var, jS, zO, strR3, pVar, jS2, pVar2, jS3, pVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ na[] newArray(int i) {
        return new na[i];
    }
}
