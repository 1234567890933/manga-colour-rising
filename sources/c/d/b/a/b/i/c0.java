package c.d.b.a.b.i;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Parcelable.Creator<d> {
    public static void a(d dVar, Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = dVar.f3299b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = dVar.f3300c;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        int i4 = dVar.f3301d;
        parcel.writeInt(262147);
        parcel.writeInt(i4);
        b.v.c.c0(parcel, 4, dVar.f3302e, false);
        b.v.c.a0(parcel, 5, dVar.f, false);
        b.v.c.f0(parcel, 6, dVar.g, i, false);
        b.v.c.Y(parcel, 7, dVar.h, false);
        b.v.c.b0(parcel, 8, dVar.i, i, false);
        b.v.c.f0(parcel, 10, dVar.j, i, false);
        b.v.c.f0(parcel, 11, dVar.k, i, false);
        boolean z = dVar.l;
        parcel.writeInt(262156);
        parcel.writeInt(z ? 1 : 0);
        int i5 = dVar.m;
        parcel.writeInt(262157);
        parcel.writeInt(i5);
        boolean z2 = dVar.n;
        parcel.writeInt(262158);
        parcel.writeInt(z2 ? 1 : 0);
        b.v.c.c0(parcel, 15, dVar.o, false);
        b.v.c.X0(parcel, iD0);
    }

    @Override // android.os.Parcelable.Creator
    public final d createFromParcel(Parcel parcel) {
        int iX = b.v.c.X(parcel);
        int iR = 0;
        int iR2 = 0;
        int iR3 = 0;
        boolean zO = false;
        int iR4 = 0;
        boolean zO2 = false;
        String strR = null;
        IBinder iBinderQ = null;
        Scope[] scopeArr = null;
        Bundle bundleN = null;
        Account account = null;
        c.d.b.a.b.c[] cVarArr = null;
        c.d.b.a.b.c[] cVarArr2 = null;
        String strR2 = null;
        while (parcel.dataPosition() < iX) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iR = b.v.c.R(parcel, i);
                    break;
                case 2:
                    iR2 = b.v.c.R(parcel, i);
                    break;
                case 3:
                    iR3 = b.v.c.R(parcel, i);
                    break;
                case 4:
                    strR = b.v.c.r(parcel, i);
                    break;
                case 5:
                    iBinderQ = b.v.c.Q(parcel, i);
                    break;
                case 6:
                    scopeArr = (Scope[]) b.v.c.u(parcel, i, Scope.CREATOR);
                    break;
                case 7:
                    bundleN = b.v.c.n(parcel, i);
                    break;
                case '\b':
                    account = (Account) b.v.c.q(parcel, i, Account.CREATOR);
                    break;
                case '\t':
                default:
                    b.v.c.U(parcel, i);
                    break;
                case '\n':
                    cVarArr = (c.d.b.a.b.c[]) b.v.c.u(parcel, i, c.d.b.a.b.c.CREATOR);
                    break;
                case 11:
                    cVarArr2 = (c.d.b.a.b.c[]) b.v.c.u(parcel, i, c.d.b.a.b.c.CREATOR);
                    break;
                case '\f':
                    zO = b.v.c.O(parcel, i);
                    break;
                case '\r':
                    iR4 = b.v.c.R(parcel, i);
                    break;
                case 14:
                    zO2 = b.v.c.O(parcel, i);
                    break;
                case 15:
                    strR2 = b.v.c.r(parcel, i);
                    break;
            }
        }
        b.v.c.v(parcel, iX);
        return new d(iR, iR2, iR3, strR, iBinderQ, scopeArr, bundleN, account, cVarArr, cVarArr2, zO, iR4, zO2, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ d[] newArray(int i) {
        return new d[i];
    }
}
