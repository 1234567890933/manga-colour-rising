package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class t9 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<t9> CREATOR = new u9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f7432c;

    public t9(String str, Bundle bundle) {
        this.f7431b = str;
        this.f7432c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 1, this.f7431b, false);
        b.v.c.Y(parcel, 2, this.f7432c, false);
        b.v.c.X0(parcel, iD0);
    }
}
