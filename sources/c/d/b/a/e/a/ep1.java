package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ep1 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<ep1> CREATOR = new fp1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f4391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4392d;

    public ep1() {
        this(1, null, 1);
    }

    public ep1(int i, byte[] bArr, int i2) {
        this.f4390b = i;
        this.f4391c = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
        this.f4392d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f4390b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        b.v.c.Z(parcel, 2, this.f4391c, false);
        int i3 = this.f4392d;
        parcel.writeInt(262147);
        parcel.writeInt(i3);
        b.v.c.X0(parcel, iD0);
    }
}
