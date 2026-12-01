package c.d.b.a.a.v.b;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class r extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<r> CREATOR = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3114c;

    public r(String str, int i) {
        this.f3113b = str == null ? "" : str;
        this.f3114c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f3113b, false);
        int i2 = this.f3114c;
        parcel.writeInt(262146);
        parcel.writeInt(i2);
        b.v.c.X0(parcel, iD0);
    }
}
