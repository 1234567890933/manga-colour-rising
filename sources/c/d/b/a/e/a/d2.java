package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<d2> CREATOR = new e2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4022d;

    public d2(c.d.b.a.a.r rVar) {
        this(rVar.f2982a, rVar.f2983b, rVar.f2984c);
    }

    public d2(boolean z, boolean z2, boolean z3) {
        this.f4020b = z;
        this.f4021c = z2;
        this.f4022d = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        boolean z = this.f4020b;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f4021c;
        parcel.writeInt(262147);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.f4022d;
        parcel.writeInt(262148);
        parcel.writeInt(z3 ? 1 : 0);
        b.v.c.X0(parcel, iD0);
    }
}
