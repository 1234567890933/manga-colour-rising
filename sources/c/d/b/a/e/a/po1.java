package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class po1 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<po1> CREATOR = new qo1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f6730c;

    public po1(int i, byte[] bArr) {
        this.f6729b = i;
        this.f6730c = bArr;
    }

    public po1(byte[] bArr) {
        this.f6729b = 1;
        this.f6730c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f6729b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        b.v.c.Z(parcel, 2, this.f6730c, false);
        b.v.c.X0(parcel, iD0);
    }
}
