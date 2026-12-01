package c.d.b.a.b;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator<b> {
    @Override // android.os.Parcelable.Creator
    public final b createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        PendingIntent pendingIntent = null;
        int iR = 0;
        int iR2 = 0;
        String strR = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                iR2 = b.v.c.R(parcel, i);
            } else if (c2 == 3) {
                pendingIntent = (PendingIntent) b.v.c.q(parcel, i, PendingIntent.CREATOR);
            } else if (c2 != 4) {
                b.v.c.U(parcel, i);
            } else {
                strR = b.v.c.r(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new b(iR, iR2, pendingIntent, strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ b[] newArray(int i) {
        return new b[i];
    }
}
