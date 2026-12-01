package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class xj implements Parcelable.Creator<wj> {
    @Override // android.os.Parcelable.Creator
    public final wj createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        boolean zO2 = false;
        boolean zO3 = false;
        boolean zO4 = false;
        String strR = null;
        String strR2 = null;
        ArrayList<String> arrayListT = null;
        ArrayList<String> arrayListT2 = null;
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
                    zO = b.v.c.O(parcel, i);
                    break;
                case 5:
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case 6:
                    arrayListT = b.v.c.t(parcel, i);
                    break;
                case 7:
                    zO3 = b.v.c.O(parcel, i);
                    break;
                case '\b':
                    zO4 = b.v.c.O(parcel, i);
                    break;
                case '\t':
                    arrayListT2 = b.v.c.t(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new wj(strR, strR2, zO, zO2, arrayListT, zO3, zO4, arrayListT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ wj[] newArray(int i) {
        return new wj[i];
    }
}
