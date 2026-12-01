package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ms2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<ms2> CREATOR = new ns2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xr2 f6138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f6139e;

    public ms2(String str, long j, xr2 xr2Var, Bundle bundle) {
        this.f6136b = str;
        this.f6137c = j;
        this.f6138d = xr2Var;
        this.f6139e = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f6136b, false);
        long j = this.f6137c;
        parcel.writeInt(524290);
        parcel.writeLong(j);
        b.v.c.b0(parcel, 3, this.f6138d, i, false);
        b.v.c.Y(parcel, 4, this.f6139e, false);
        b.v.c.X0(parcel, iD0);
    }
}
