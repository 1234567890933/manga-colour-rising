package c.d.b.a.a.v;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator<l> {
    @Override // android.os.Parcelable.Creator
    public final l createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        boolean zO2 = false;
        boolean zO3 = false;
        int iR = 0;
        boolean zO4 = false;
        boolean zO5 = false;
        boolean zO6 = false;
        String strR = null;
        float fP = 0.0f;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 3:
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case 4:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 5:
                    zO3 = b.v.c.O(parcel, i);
                    break;
                case 6:
                    fP = b.v.c.P(parcel, i);
                    break;
                case 7:
                    iR = b.v.c.R(parcel, i);
                    break;
                case '\b':
                    zO4 = b.v.c.O(parcel, i);
                    break;
                case '\t':
                    zO5 = b.v.c.O(parcel, i);
                    break;
                case '\n':
                    zO6 = b.v.c.O(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new l(zO, zO2, strR, zO3, fP, iR, zO4, zO5, zO6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ l[] newArray(int i) {
        return new l[i];
    }
}
