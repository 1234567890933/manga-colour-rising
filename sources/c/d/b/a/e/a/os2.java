package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class os2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<os2> CREATOR = new ps2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6543b;

    public os2(int i) {
        this.f6543b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f6543b;
        parcel.writeInt(262146);
        parcel.writeInt(i2);
        b.v.c.X0(parcel, iD0);
    }
}
