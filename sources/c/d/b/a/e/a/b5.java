package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b5 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<b5> CREATOR = new c5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3638e;
    public final int f;
    public final d2 g;
    public final boolean h;
    public final int i;

    public b5(int i, boolean z, int i2, boolean z2, int i3, d2 d2Var, boolean z3, int i4) {
        this.f3635b = i;
        this.f3636c = z;
        this.f3637d = i2;
        this.f3638e = z2;
        this.f = i3;
        this.g = d2Var;
        this.h = z3;
        this.i = i4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b5(c.d.b.a.a.t.d dVar) {
        boolean z = dVar.f2988a;
        int i = dVar.f2989b;
        boolean z2 = dVar.f2991d;
        int i2 = dVar.f2992e;
        c.d.b.a.a.r rVar = dVar.f;
        this(4, z, i, z2, i2, rVar != null ? new d2(rVar) : null, dVar.g, dVar.f2990c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f3635b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        boolean z = this.f3636c;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        int i3 = this.f3637d;
        parcel.writeInt(262147);
        parcel.writeInt(i3);
        boolean z2 = this.f3638e;
        parcel.writeInt(262148);
        parcel.writeInt(z2 ? 1 : 0);
        int i4 = this.f;
        parcel.writeInt(262149);
        parcel.writeInt(i4);
        b.v.c.b0(parcel, 6, this.g, i, false);
        boolean z3 = this.h;
        parcel.writeInt(262151);
        parcel.writeInt(z3 ? 1 : 0);
        int i5 = this.i;
        parcel.writeInt(262152);
        parcel.writeInt(i5);
        b.v.c.X0(parcel, iD0);
    }
}
