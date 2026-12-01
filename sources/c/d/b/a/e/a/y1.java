package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<y1> CREATOR = new z1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8465c;

    public y1(int i, int i2) {
        this.f8464b = i;
        this.f8465c = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f8464b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = this.f8465c;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        b.v.c.X0(parcel, iD0);
    }
}
