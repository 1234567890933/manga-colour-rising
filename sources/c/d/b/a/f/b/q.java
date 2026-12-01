package c.d.b.a.f.b;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator<o> {
    @Override // android.os.Parcelable.Creator
    public final o createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        Bundle bundleN = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            if (((char) i) != 2) {
                b.v.c.U(parcel, i);
            } else {
                bundleN = b.v.c.n(parcel, i);
            }
        }
        b.v.c.v(parcel, iX);
        return new o(bundleN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ o[] newArray(int i) {
        return new o[i];
    }
}
