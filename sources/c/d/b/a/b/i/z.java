package c.d.b.a.b.i;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class z extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<z> CREATOR = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f3343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.d.b.a.b.c[] f3344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f3346e;

    public z() {
    }

    public z(Bundle bundle, c.d.b.a.b.c[] cVarArr, int i, c cVar) {
        this.f3343b = bundle;
        this.f3344c = cVarArr;
        this.f3345d = i;
        this.f3346e = cVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.Y(parcel, 1, this.f3343b, false);
        b.v.c.f0(parcel, 2, this.f3344c, i, false);
        int i2 = this.f3345d;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        b.v.c.b0(parcel, 4, this.f3346e, i, false);
        b.v.c.X0(parcel, iD0);
    }
}
