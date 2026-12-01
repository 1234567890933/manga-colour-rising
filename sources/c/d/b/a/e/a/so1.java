package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class so1 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<so1> CREATOR = new to1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7339d;

    public so1(int i, String str, String str2) {
        this.f7337b = i;
        this.f7338c = str;
        this.f7339d = str2;
    }

    public so1(String str, String str2) {
        this.f7337b = 1;
        this.f7338c = str;
        this.f7339d = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        int i2 = this.f7337b;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        b.v.c.c0(parcel, 2, this.f7338c, false);
        b.v.c.c0(parcel, 3, this.f7339d, false);
        b.v.c.X0(parcel, iD0);
    }
}
