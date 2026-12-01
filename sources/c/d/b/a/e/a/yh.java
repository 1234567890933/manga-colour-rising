package c.d.b.a.e.a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class yh implements Parcelable.Creator<xh> {
    @Override // android.os.Parcelable.Creator
    public final xh createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        Bundle bundleN = null;
        tm tmVar = null;
        ApplicationInfo applicationInfo = null;
        String strR = null;
        ArrayList<String> arrayListT = null;
        PackageInfo packageInfo = null;
        String strR2 = null;
        String strR3 = null;
        xh1 xh1Var = null;
        String strR4 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    bundleN = b.v.c.n(parcel, i);
                    break;
                case 2:
                    tmVar = (tm) b.v.c.q(parcel, i, tm.CREATOR);
                    break;
                case 3:
                    applicationInfo = (ApplicationInfo) b.v.c.q(parcel, i, ApplicationInfo.CREATOR);
                    break;
                case 4:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 5:
                    arrayListT = b.v.c.t(parcel, i);
                    break;
                case 6:
                    packageInfo = (PackageInfo) b.v.c.q(parcel, i, PackageInfo.CREATOR);
                    break;
                case 7:
                    strR2 = b.v.c.r(parcel, i);
                    break;
                case '\b':
                default:
                    b.v.c.U(parcel, i);
                    break;
                case '\t':
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case '\n':
                    xh1Var = (xh1) b.v.c.q(parcel, i, xh1.CREATOR);
                    break;
                case 11:
                    strR4 = b.v.c.r(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new xh(bundleN, tmVar, applicationInfo, strR, arrayListT, packageInfo, strR2, strR3, xh1Var, strR4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ xh[] newArray(int i) {
        return new xh[i];
    }
}
