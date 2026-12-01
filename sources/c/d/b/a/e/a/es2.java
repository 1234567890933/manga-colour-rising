package c.d.b.a.e.a;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class es2 implements Parcelable.Creator<ds2> {
    @Override // android.os.Parcelable.Creator
    public final ds2 createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        int iR2 = 0;
        boolean zO = false;
        int iR3 = 0;
        boolean zO2 = false;
        boolean zO3 = false;
        int iR4 = 0;
        int iR5 = 0;
        Bundle bundleN = null;
        ArrayList<String> arrayListT = null;
        String strR = null;
        a2 a2Var = null;
        Location location = null;
        String strR2 = null;
        Bundle bundleN2 = null;
        Bundle bundleN3 = null;
        ArrayList<String> arrayListT2 = null;
        String strR3 = null;
        String strR4 = null;
        vr2 vr2Var = null;
        String strR5 = null;
        ArrayList<String> arrayListT3 = null;
        long jS = 0;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 2:
                    jS = b.v.c.S(parcel, i);
                    break;
                case 3:
                    bundleN = b.v.c.n(parcel, i);
                    break;
                case 4:
                    iR2 = b.v.c.R(parcel, i);
                    break;
                case 5:
                    arrayListT = b.v.c.t(parcel, i);
                    break;
                case 6:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 7:
                    iR3 = b.v.c.R(parcel, i);
                    break;
                case '\b':
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case '\t':
                    strR = b.v.c.r(parcel, i);
                    break;
                case '\n':
                    a2Var = (a2) b.v.c.q(parcel, i, a2.CREATOR);
                    break;
                case 11:
                    location = (Location) b.v.c.q(parcel, i, Location.CREATOR);
                    break;
                case '\f':
                    strR2 = b.v.c.r(parcel, i);
                    break;
                case '\r':
                    bundleN2 = b.v.c.n(parcel, i);
                    break;
                case 14:
                    bundleN3 = b.v.c.n(parcel, i);
                    break;
                case 15:
                    arrayListT2 = b.v.c.t(parcel, i);
                    break;
                case 16:
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case 17:
                    strR4 = b.v.c.r(parcel, i);
                    break;
                case 18:
                    zO3 = b.v.c.O(parcel, i);
                    break;
                case 19:
                    vr2Var = (vr2) b.v.c.q(parcel, i, vr2.CREATOR);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    iR4 = b.v.c.R(parcel, i);
                    break;
                case 21:
                    strR5 = b.v.c.r(parcel, i);
                    break;
                case 22:
                    arrayListT3 = b.v.c.t(parcel, i);
                    break;
                case 23:
                    iR5 = b.v.c.R(parcel, i);
                    break;
                default:
                    b.v.c.U(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new ds2(iR, jS, bundleN, iR2, arrayListT, zO, iR3, zO2, strR, a2Var, location, strR2, bundleN2, bundleN3, arrayListT2, strR3, strR4, zO3, vr2Var, iR4, strR5, arrayListT3, iR5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ds2[] newArray(int i) {
        return new ds2[i];
    }
}
