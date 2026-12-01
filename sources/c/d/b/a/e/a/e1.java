package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<e1> CREATOR = new f1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4233b;

    public e1(int i) {
        this.f4233b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f4233b;
        parcel.writeInt(262146);
        parcel.writeInt(i2);
        b.v.c.X0(parcel, iD0);
    }
}
