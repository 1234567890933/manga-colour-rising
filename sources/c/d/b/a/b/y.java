package c.d.b.a.b;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class y extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<y> CREATOR = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f3375e;
    public final boolean f;

    public y(String str, boolean z, boolean z2, IBinder iBinder, boolean z3) {
        this.f3372b = str;
        this.f3373c = z;
        this.f3374d = z2;
        this.f3375e = (Context) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder));
        this.f = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f3372b, false);
        boolean z = this.f3373c;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f3374d;
        parcel.writeInt(262147);
        parcel.writeInt(z2 ? 1 : 0);
        b.v.c.a0(parcel, 4, new c.d.b.a.c.b(this.f3375e), false);
        boolean z3 = this.f;
        parcel.writeInt(262149);
        parcel.writeInt(z3 ? 1 : 0);
        b.v.c.X0(parcel, iD0);
    }
}
