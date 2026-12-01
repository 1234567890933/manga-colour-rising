package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b9 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<b9> CREATOR = new c9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f3660e;
    public final String[] f;
    public final String[] g;
    public final boolean h;
    public final long i;

    public b9(boolean z, String str, int i, byte[] bArr, String[] strArr, String[] strArr2, boolean z2, long j) {
        this.f3657b = z;
        this.f3658c = str;
        this.f3659d = i;
        this.f3660e = bArr;
        this.f = strArr;
        this.g = strArr2;
        this.h = z2;
        this.i = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        boolean z = this.f3657b;
        parcel.writeInt(262145);
        parcel.writeInt(z ? 1 : 0);
        b.v.c.c0(parcel, 2, this.f3658c, false);
        int i2 = this.f3659d;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        b.v.c.Z(parcel, 4, this.f3660e, false);
        b.v.c.d0(parcel, 5, this.f, false);
        b.v.c.d0(parcel, 6, this.g, false);
        boolean z2 = this.h;
        parcel.writeInt(262151);
        parcel.writeInt(z2 ? 1 : 0);
        long j = this.i;
        parcel.writeInt(524296);
        parcel.writeLong(j);
        b.v.c.X0(parcel, iD0);
    }
}
