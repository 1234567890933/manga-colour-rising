package c.d.b.a.f.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class da implements Parcelable.Creator<ba> {
    @Override // android.os.Parcelable.Creator
    public final ba createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        int iR = 0;
        boolean zO2 = false;
        boolean zO3 = true;
        boolean zO4 = true;
        boolean zO5 = true;
        long jS = 0;
        long jS2 = 0;
        long jS3 = 0;
        long jS4 = 0;
        long jS5 = 0;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        String strR6 = null;
        String strR7 = null;
        Boolean boolValueOf = null;
        ArrayList<String> arrayListT = null;
        String strR8 = null;
        long jS6 = -2147483648L;
        String strR9 = "";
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
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case 5:
                    strR4 = b.v.c.r(parcel, i);
                    break;
                case 6:
                    jS = b.v.c.S(parcel, i);
                    break;
                case 7:
                    jS2 = b.v.c.S(parcel, i);
                    break;
                case '\b':
                    strR5 = b.v.c.r(parcel, i);
                    break;
                case '\t':
                    zO3 = b.v.c.O(parcel, i);
                    break;
                case '\n':
                    zO = b.v.c.O(parcel, i);
                    break;
                case 11:
                    jS6 = b.v.c.S(parcel, i);
                    break;
                case '\f':
                    strR6 = b.v.c.r(parcel, i);
                    break;
                case '\r':
                    jS3 = b.v.c.S(parcel, i);
                    break;
                case 14:
                    jS4 = b.v.c.S(parcel, i);
                    break;
                case 15:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 16:
                    zO4 = b.v.c.O(parcel, i);
                    break;
                case 17:
                    zO5 = b.v.c.O(parcel, i);
                    break;
                case 18:
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case 19:
                    strR7 = b.v.c.r(parcel, i);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                default:
                    b.v.c.U(parcel, i);
                    break;
                case 21:
                    int iT = b.v.c.T(parcel, i);
                    if (iT != 0) {
                        b.v.c.L0(parcel, i, iT, 4);
                        boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case 22:
                    jS5 = b.v.c.S(parcel, i);
                    break;
                case 23:
                    arrayListT = b.v.c.t(parcel, i);
                    break;
                case 24:
                    strR8 = b.v.c.r(parcel, i);
                    break;
                case 25:
                    strR9 = b.v.c.r(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new ba(strR, strR2, strR3, strR4, jS, jS2, strR5, zO3, zO, jS6, strR6, jS3, jS4, iR, zO4, zO5, zO2, strR7, boolValueOf, jS5, arrayListT, strR8, strR9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ba[] newArray(int i) {
        return new ba[i];
    }
}
