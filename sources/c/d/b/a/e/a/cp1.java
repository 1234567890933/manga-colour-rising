package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class cp1 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<cp1> CREATOR = new dp1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3960e;
    public final int f;

    public cp1(int i, int i2, int i3, String str, String str2) {
        this.f3957b = i;
        this.f3958c = i2;
        this.f3959d = str;
        this.f3960e = str2;
        this.f = i3;
    }

    public cp1(nc2 nc2Var, String str, String str2) {
        int i = nc2Var.f6243b;
        this.f3957b = 1;
        this.f3958c = 1;
        this.f3959d = str;
        this.f3960e = str2;
        this.f = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f3957b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = this.f3958c;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        b.v.c.c0(parcel, 3, this.f3959d, false);
        b.v.c.c0(parcel, 4, this.f3960e, false);
        int i4 = this.f;
        parcel.writeInt(262149);
        parcel.writeInt(i4);
        b.v.c.X0(parcel, iD0);
    }
}
