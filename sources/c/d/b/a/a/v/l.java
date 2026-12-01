package c.d.b.a.a.v;

import android.os.Parcel;
import android.os.Parcelable;
import c.d.b.a.b.i.k.a;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3168e;
    public final float f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public l(boolean z, boolean z2, String str, boolean z3, float f, int i, boolean z4, boolean z5, boolean z6) {
        this.f3165b = z;
        this.f3166c = z2;
        this.f3167d = str;
        this.f3168e = z3;
        this.f = f;
        this.g = i;
        this.h = z4;
        this.i = z5;
        this.j = z6;
    }

    public l(boolean z, boolean z2, boolean z3, float f, boolean z4, boolean z5, boolean z6) {
        this(z, z2, null, z3, f, -1, z4, z5, z6);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        boolean z = this.f3165b;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f3166c;
        parcel.writeInt(262147);
        parcel.writeInt(z2 ? 1 : 0);
        b.v.c.c0(parcel, 4, this.f3167d, false);
        boolean z3 = this.f3168e;
        parcel.writeInt(262149);
        parcel.writeInt(z3 ? 1 : 0);
        float f = this.f;
        parcel.writeInt(262150);
        parcel.writeFloat(f);
        int i2 = this.g;
        parcel.writeInt(262151);
        parcel.writeInt(i2);
        boolean z4 = this.h;
        parcel.writeInt(262152);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = this.i;
        parcel.writeInt(262153);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.j;
        parcel.writeInt(262154);
        parcel.writeInt(z6 ? 1 : 0);
        b.v.c.X0(parcel, iD0);
    }
}
