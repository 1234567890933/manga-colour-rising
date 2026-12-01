package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<e> CREATOR = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8928e;
    public final String f;
    public final String g;
    public final Bundle h;

    public e(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle) {
        this.f8925b = j;
        this.f8926c = j2;
        this.f8927d = z;
        this.f8928e = str;
        this.f = str2;
        this.g = str3;
        this.h = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        long j = this.f8925b;
        parcel.writeInt(524289);
        parcel.writeLong(j);
        long j2 = this.f8926c;
        parcel.writeInt(524290);
        parcel.writeLong(j2);
        boolean z = this.f8927d;
        parcel.writeInt(262147);
        parcel.writeInt(z ? 1 : 0);
        b.v.c.c0(parcel, 4, this.f8928e, false);
        b.v.c.c0(parcel, 5, this.f, false);
        b.v.c.c0(parcel, 6, this.g, false);
        b.v.c.Y(parcel, 7, this.h, false);
        b.v.c.X0(parcel, iD0);
    }
}
