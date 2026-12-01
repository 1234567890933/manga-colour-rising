package c.d.b.a.b.h;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator<Status> {
    @Override // android.os.Parcelable.Creator
    public final Status createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        int iR2 = 0;
        String strR = null;
        PendingIntent pendingIntent = null;
        c.d.b.a.b.b bVar = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            char c2 = (char) i;
            if (c2 == 1) {
                iR2 = b.v.c.R(parcel, i);
            } else if (c2 == 2) {
                strR = b.v.c.r(parcel, i);
            } else if (c2 == 3) {
                pendingIntent = (PendingIntent) b.v.c.q(parcel, i, PendingIntent.CREATOR);
            } else if (c2 == 4) {
                bVar = (c.d.b.a.b.b) b.v.c.q(parcel, i, c.d.b.a.b.b.CREATOR);
            } else if (c2 != 1000) {
                b.v.c.U(parcel, i);
            } else {
                iR = b.v.c.R(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new Status(iR, iR2, strR, pendingIntent, bVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Status[] newArray(int i) {
        return new Status[i];
    }
}
