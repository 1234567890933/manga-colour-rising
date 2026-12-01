package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class js2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<js2> CREATOR = new ls2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5484e;

    public js2(int i, int i2, String str, long j) {
        this.f5481b = i;
        this.f5482c = i2;
        this.f5483d = str;
        this.f5484e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f5481b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        int i3 = this.f5482c;
        parcel.writeInt(262146);
        parcel.writeInt(i3);
        b.v.c.c0(parcel, 3, this.f5483d, false);
        long j = this.f5484e;
        parcel.writeInt(524292);
        parcel.writeLong(j);
        b.v.c.X0(parcel, iD0);
    }
}
