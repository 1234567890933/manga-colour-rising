package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ph implements Parcelable.Creator<oh> {
    @Override // android.os.Parcelable.Creator
    public final oh createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        ArrayList<String> arrayListT = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 2) {
                zO = b.v.c.O(parcel, i);
            } else if (c2 != 3) {
                b.v.c.U(parcel, i);
            } else {
                arrayListT = b.v.c.t(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new oh(zO, arrayListT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ oh[] newArray(int i) {
        return new oh[i];
    }
}
