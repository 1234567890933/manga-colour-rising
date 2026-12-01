package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class si implements Parcelable.Creator<ri> {
    @Override // android.os.Parcelable.Creator
    public final ri createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        ds2 ds2Var = null;
        String strR = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 2) {
                ds2Var = (ds2) b.v.c.q(parcel, i, ds2.CREATOR);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                strR = b.v.c.r(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new ri(ds2Var, strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ri[] newArray(int i) {
        return new ri[i];
    }
}
