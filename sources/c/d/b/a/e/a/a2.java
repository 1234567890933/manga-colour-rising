package c.d.b.a.e.a;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<a2> CREATOR = new b2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3392b;

    public a2() {
        throw null;
    }

    public a2(String str) {
        this.f3392b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 15, this.f3392b, false);
        b.v.c.X0(parcel, iD0);
    }
}
