package c.d.b.a.a.v.a;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator<f> {
    @Override // android.os.Parcelable.Creator
    public final f createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        String strR6 = null;
        String strR7 = null;
        Intent intent = null;
        IBinder iBinderQ = null;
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
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case 5:
                    strR4 = b.v.c.r(parcel, i);
                    break;
                case 6:
                    strR5 = b.v.c.r(parcel, i);
                    break;
                case 7:
                    strR6 = b.v.c.r(parcel, i);
                    break;
                case '\b':
                    strR7 = b.v.c.r(parcel, i);
                    break;
                case '\t':
                    intent = (Intent) b.v.c.q(parcel, i, Intent.CREATOR);
                    break;
                case '\n':
                    iBinderQ = b.v.c.Q(parcel, i);
                    break;
                case 11:
                    zO = b.v.c.O(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new f(strR, strR2, strR3, strR4, strR5, strR6, strR7, intent, iBinderQ, zO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ f[] newArray(int i) {
        return new f[i];
    }
}
