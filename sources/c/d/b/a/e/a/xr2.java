package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class xr2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<xr2> CREATOR = new yr2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xr2 f8425e;
    public IBinder f;

    public xr2(int i, String str, String str2, xr2 xr2Var, IBinder iBinder) {
        this.f8422b = i;
        this.f8423c = str;
        this.f8424d = str2;
        this.f8425e = xr2Var;
        this.f = iBinder;
    }

    public final c.d.b.a.a.a t() {
        xr2 xr2Var = this.f8425e;
        return new c.d.b.a.a.a(this.f8422b, this.f8423c, this.f8424d, xr2Var == null ? null : new c.d.b.a.a.a(xr2Var.f8422b, xr2Var.f8423c, xr2Var.f8424d));
    }

    public final c.d.b.a.a.l u() {
        x0 w0Var;
        xr2 xr2Var = this.f8425e;
        c.d.b.a.a.a aVar = xr2Var == null ? null : new c.d.b.a.a.a(xr2Var.f8422b, xr2Var.f8423c, xr2Var.f8424d);
        int i = this.f8422b;
        String str = this.f8423c;
        String str2 = this.f8424d;
        IBinder iBinder = this.f;
        if (iBinder == null) {
            w0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            w0Var = iInterfaceQueryLocalInterface instanceof x0 ? (x0) iInterfaceQueryLocalInterface : new w0(iBinder);
        }
        return new c.d.b.a.a.l(i, str, str2, aVar, w0Var != null ? new c.d.b.a.a.p(w0Var) : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f8422b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        b.v.c.c0(parcel, 2, this.f8423c, false);
        b.v.c.c0(parcel, 3, this.f8424d, false);
        b.v.c.b0(parcel, 4, this.f8425e, i, false);
        b.v.c.a0(parcel, 5, this.f, false);
        b.v.c.X0(parcel, iD0);
    }
}
