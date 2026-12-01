package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class m9 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<m9> CREATOR = new n9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6006e;

    public m9(String str, boolean z, int i, String str2) {
        this.f6003b = str;
        this.f6004c = z;
        this.f6005d = i;
        this.f6006e = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f6003b, false);
        boolean z = this.f6004c;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.f6005d;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        b.v.c.c0(parcel, 4, this.f6006e, false);
        b.v.c.X0(parcel, iD0);
    }
}
