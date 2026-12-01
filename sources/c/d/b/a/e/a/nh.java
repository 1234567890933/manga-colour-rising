package c.d.b.a.e.a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class nh implements Parcelable.Creator<mh> {
    @Override // android.os.Parcelable.Creator
    public final mh createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        long jS = 0;
        long jS2 = 0;
        float fP = 0.0f;
        float fP2 = 0.0f;
        int iR = 0;
        Bundle bundleN = null;
        ds2 ds2Var = null;
        hs2 hs2Var = null;
        String strR = null;
        ApplicationInfo applicationInfo = null;
        PackageInfo packageInfo = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        tm tmVar = null;
        Bundle bundleN2 = null;
        int iR2 = 0;
        ArrayList<String> arrayListT = null;
        Bundle bundleN3 = null;
        boolean zO = false;
        int iR3 = 0;
        int iR4 = 0;
        String strR5 = null;
        String strR6 = null;
        ArrayList<String> arrayListT2 = null;
        String strR7 = null;
        b5 b5Var = null;
        ArrayList<String> arrayListT3 = null;
        String strR8 = null;
        boolean zO2 = false;
        int iR5 = 0;
        int iR6 = 0;
        boolean zO3 = false;
        String strR9 = null;
        String strR10 = null;
        boolean zO4 = false;
        int iR7 = 0;
        Bundle bundleN4 = null;
        String strR11 = null;
        e1 e1Var = null;
        boolean zO5 = false;
        Bundle bundleN5 = null;
        String strR12 = null;
        String strR13 = null;
        String strR14 = null;
        boolean zO6 = false;
        ArrayList arrayList = null;
        String strR15 = null;
        ArrayList<String> arrayListT4 = null;
        int iR8 = 0;
        boolean zO7 = false;
        boolean zO8 = false;
        boolean zO9 = false;
        ArrayList<String> arrayListT5 = null;
        String strR16 = null;
        v9 v9Var = null;
        String strR17 = null;
        Bundle bundleN6 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 2:
                    bundleN = b.v.c.n(parcel, i);
                    break;
                case 3:
                    ds2Var = (ds2) b.v.c.q(parcel, i, ds2.CREATOR);
                    break;
                case 4:
                    hs2Var = (hs2) b.v.c.q(parcel, i, hs2.CREATOR);
                    break;
                case 5:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 6:
                    applicationInfo = (ApplicationInfo) b.v.c.q(parcel, i, ApplicationInfo.CREATOR);
                    break;
                case 7:
                    packageInfo = (PackageInfo) b.v.c.q(parcel, i, PackageInfo.CREATOR);
                    break;
                case '\b':
                    strR2 = b.v.c.r(parcel, i);
                    break;
                case '\t':
                    strR3 = b.v.c.r(parcel, i);
                    break;
                case '\n':
                    strR4 = b.v.c.r(parcel, i);
                    break;
                case 11:
                    tmVar = (tm) b.v.c.q(parcel, i, tm.CREATOR);
                    break;
                case '\f':
                    bundleN2 = b.v.c.n(parcel, i);
                    break;
                case '\r':
                    iR2 = b.v.c.R(parcel, i);
                    break;
                case 14:
                    arrayListT = b.v.c.t(parcel, i);
                    break;
                case 15:
                    bundleN3 = b.v.c.n(parcel, i);
                    break;
                case 16:
                    zO = b.v.c.O(parcel, i);
                    break;
                case 17:
                case 22:
                case 23:
                case 24:
                case ' ':
                case '&':
                case '>':
                default:
                    b.v.c.U(parcel, i);
                    break;
                case 18:
                    iR3 = b.v.c.R(parcel, i);
                    break;
                case 19:
                    iR4 = b.v.c.R(parcel, i);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    fP = b.v.c.P(parcel, i);
                    break;
                case 21:
                    strR5 = b.v.c.r(parcel, i);
                    break;
                case 25:
                    jS = b.v.c.S(parcel, i);
                    break;
                case 26:
                    strR6 = b.v.c.r(parcel, i);
                    break;
                case 27:
                    arrayListT2 = b.v.c.t(parcel, i);
                    break;
                case 28:
                    strR7 = b.v.c.r(parcel, i);
                    break;
                case 29:
                    b5Var = (b5) b.v.c.q(parcel, i, b5.CREATOR);
                    break;
                case 30:
                    arrayListT3 = b.v.c.t(parcel, i);
                    break;
                case 31:
                    jS2 = b.v.c.S(parcel, i);
                    break;
                case '!':
                    strR8 = b.v.c.r(parcel, i);
                    break;
                case '\"':
                    fP2 = b.v.c.P(parcel, i);
                    break;
                case '#':
                    iR5 = b.v.c.R(parcel, i);
                    break;
                case '$':
                    iR6 = b.v.c.R(parcel, i);
                    break;
                case '%':
                    zO3 = b.v.c.O(parcel, i);
                    break;
                case '\'':
                    strR9 = b.v.c.r(parcel, i);
                    break;
                case '(':
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case ')':
                    strR10 = b.v.c.r(parcel, i);
                    break;
                case '*':
                    zO4 = b.v.c.O(parcel, i);
                    break;
                case '+':
                    iR7 = b.v.c.R(parcel, i);
                    break;
                case ',':
                    bundleN4 = b.v.c.n(parcel, i);
                    break;
                case '-':
                    strR11 = b.v.c.r(parcel, i);
                    break;
                case '.':
                    e1Var = (e1) b.v.c.q(parcel, i, e1.CREATOR);
                    break;
                case '/':
                    zO5 = b.v.c.O(parcel, i);
                    break;
                case '0':
                    bundleN5 = b.v.c.n(parcel, i);
                    break;
                case '1':
                    strR12 = b.v.c.r(parcel, i);
                    break;
                case '2':
                    strR13 = b.v.c.r(parcel, i);
                    break;
                case '3':
                    strR14 = b.v.c.r(parcel, i);
                    break;
                case '4':
                    zO6 = b.v.c.O(parcel, i);
                    break;
                case '5':
                    int iT = b.v.c.T(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iT == 0) {
                        arrayList = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = parcel.readInt();
                        for (int i3 = 0; i3 < i2; i3++) {
                            arrayList2.add(Integer.valueOf(parcel.readInt()));
                        }
                        parcel.setDataPosition(iDataPosition + iT);
                        arrayList = arrayList2;
                    }
                    break;
                case '6':
                    strR15 = b.v.c.r(parcel, i);
                    break;
                case '7':
                    arrayListT4 = b.v.c.t(parcel, i);
                    break;
                case '8':
                    iR8 = b.v.c.R(parcel, i);
                    break;
                case '9':
                    zO7 = b.v.c.O(parcel, i);
                    break;
                case ':':
                    zO8 = b.v.c.O(parcel, i);
                    break;
                case ';':
                    zO9 = b.v.c.O(parcel, i);
                    break;
                case '<':
                    arrayListT5 = b.v.c.t(parcel, i);
                    break;
                case '=':
                    strR16 = b.v.c.r(parcel, i);
                    break;
                case '?':
                    v9Var = (v9) b.v.c.q(parcel, i, v9.CREATOR);
                    break;
                case '@':
                    strR17 = b.v.c.r(parcel, i);
                    break;
                case 'A':
                    bundleN6 = b.v.c.n(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new mh(iR, bundleN, ds2Var, hs2Var, strR, applicationInfo, packageInfo, strR2, strR3, strR4, tmVar, bundleN2, iR2, arrayListT, bundleN3, zO, iR3, iR4, fP, strR5, jS, strR6, arrayListT2, strR7, b5Var, arrayListT3, jS2, strR8, fP2, zO2, iR5, iR6, zO3, strR9, strR10, zO4, iR7, bundleN4, strR11, e1Var, zO5, bundleN5, strR12, strR13, strR14, zO6, arrayList, strR15, arrayListT4, iR8, zO7, zO8, zO9, arrayListT5, strR16, v9Var, strR17, bundleN6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ mh[] newArray(int i) {
        return new mh[i];
    }
}
