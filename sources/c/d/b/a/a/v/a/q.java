package c.d.b.a.a.v.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import c.d.b.a.e.a.tm;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator<AdOverlayInfoParcel> {
    @Override // android.os.Parcelable.Creator
    public final AdOverlayInfoParcel createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        boolean zO = false;
        int iR = 0;
        int iR2 = 0;
        f fVar = null;
        IBinder iBinderQ = null;
        IBinder iBinderQ2 = null;
        IBinder iBinderQ3 = null;
        IBinder iBinderQ4 = null;
        String strR = null;
        String strR2 = null;
        IBinder iBinderQ5 = null;
        String strR3 = null;
        tm tmVar = null;
        String strR4 = null;
        c.d.b.a.a.v.l lVar = null;
        IBinder iBinderQ6 = null;
        String strR5 = null;
        IBinder iBinderQ7 = null;
        IBinder iBinderQ8 = null;
        IBinder iBinderQ9 = null;
        IBinder iBinderQ10 = null;
        String strR6 = null;
        String strR7 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    fVar = (f) b.v.c.q(parcel, i, f.CREATOR);
                    break;
                case 3:
                    iBinderQ = b.v.c.Q(parcel, i);
                    break;
                case 4:
                    iBinderQ2 = b.v.c.Q(parcel, i);
                    break;
                case 5:
                    iBinderQ3 = b.v.c.Q(parcel, i);
                    break;
                case 6:
                    iBinderQ4 = b.v.c.Q(parcel, i);
                    break;
                case 7:
                    strR = b.v.c.r(parcel, i);
                    break;
                case '\b':
                    zO = b.v.c.O(parcel, i);
                    break;
                case '\t':
                    strR2 = b.v.c.r(parcel, i);
                    break;
                case '\n':
                    iBinderQ5 = b.v.c.Q(parcel, i);
                    break;
                case 11:
                    iR = b.v.c.R(parcel, i);
                    break;
                case '\f':
                    iR2 = b.v.c.R(parcel, i);
                    break;
                case '\r':
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case 14:
                    tmVar = (tm) b.v.c.q(parcel, i, tm.CREATOR);
                    break;
                case 15:
                default:
                    b.v.c.U(parcel, i);
                    break;
                case 16:
                    strR4 = b.v.c.r(parcel, i);
                    break;
                case 17:
                    lVar = (c.d.b.a.a.v.l) b.v.c.q(parcel, i, c.d.b.a.a.v.l.CREATOR);
                    break;
                case 18:
                    iBinderQ6 = b.v.c.Q(parcel, i);
                    break;
                case 19:
                    strR5 = b.v.c.r(parcel, i);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    iBinderQ7 = b.v.c.Q(parcel, i);
                    break;
                case 21:
                    iBinderQ8 = b.v.c.Q(parcel, i);
                    break;
                case 22:
                    iBinderQ9 = b.v.c.Q(parcel, i);
                    break;
                case 23:
                    iBinderQ10 = b.v.c.Q(parcel, i);
                    break;
                case 24:
                    strR6 = b.v.c.r(parcel, i);
                    break;
                case 25:
                    strR7 = b.v.c.r(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new AdOverlayInfoParcel(fVar, iBinderQ, iBinderQ2, iBinderQ3, iBinderQ4, strR, zO, strR2, iBinderQ5, iR, iR2, strR3, tmVar, strR4, lVar, iBinderQ6, strR5, iBinderQ7, iBinderQ8, iBinderQ9, iBinderQ10, strR6, strR7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ AdOverlayInfoParcel[] newArray(int i) {
        return new AdOverlayInfoParcel[i];
    }
}
