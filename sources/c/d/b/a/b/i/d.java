package c.d.b.a.b.i;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public class d extends c.d.b.a.b.i.k.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<d> CREATOR = new c0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3302e;
    public IBinder f;
    public Scope[] g;
    public Bundle h;
    public Account i;
    public c.d.b.a.b.c[] j;
    public c.d.b.a.b.c[] k;
    public boolean l;
    public int m;
    public boolean n;
    public final String o;

    public d(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, c.d.b.a.b.c[] cVarArr, c.d.b.a.b.c[] cVarArr2, boolean z, int i4, boolean z2, String str2) {
        this.f3299b = i;
        this.f3300c = i2;
        this.f3301d = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f3302e = "com.google.android.gms";
        } else {
            this.f3302e = str;
        }
        if (i < 2) {
            Account accountA = null;
            if (iBinder != null) {
                int i5 = f.a.f3315b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                f i0Var = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new i0(iBinder);
                int i6 = a.f3288c;
                if (i0Var != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            accountA = i0Var.a();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.i = accountA;
        } else {
            this.f = iBinder;
            this.i = account;
        }
        this.g = scopeArr;
        this.h = bundle;
        this.j = cVarArr;
        this.k = cVarArr2;
        this.l = z;
        this.m = i4;
        this.n = z2;
        this.o = str2;
    }

    public d(int i, String str) {
        this.f3299b = 6;
        this.f3301d = c.d.b.a.b.d.f3266a;
        this.f3300c = i;
        this.l = true;
        this.o = null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        c0.a(this, parcel, i);
    }
}
