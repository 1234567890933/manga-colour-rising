package c.d.b.a.b.i;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Parcelable.Creator<c> {
    @Override // android.os.Parcelable.Creator
    public final c createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        boolean zO2 = false;
        int iR = 0;
        j jVar = null;
        int[] iArrP = null;
        int[] iArrP2 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    jVar = (j) b.v.c.q(parcel, i, j.CREATOR);
                    break;
                case 2:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 3:
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case 4:
                    iArrP = b.v.c.p(parcel, i);
                    break;
                case 5:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 6:
                    iArrP2 = b.v.c.p(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new c(jVar, zO, zO2, iArrP, iR, iArrP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ c[] newArray(int i) {
        return new c[i];
    }
}
