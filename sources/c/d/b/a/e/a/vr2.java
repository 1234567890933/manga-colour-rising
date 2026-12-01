package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class vr2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<vr2> CREATOR = new wr2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8014c;

    public vr2(String str, String str2) {
        this.f8013b = str;
        this.f8014c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f8013b, false);
        b.v.c.c0(parcel, 2, this.f8014c, false);
        b.v.c.X0(parcel, iD0);
    }
}
