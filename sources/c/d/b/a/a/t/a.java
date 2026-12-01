package c.d.b.a.a.t;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c.d.b.a.b.i.k.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<a> CREATOR = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f2987c;

    public a(boolean z, IBinder iBinder) {
        this.f2986b = z;
        this.f2987c = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        boolean z = this.f2986b;
        parcel.writeInt(262145);
        parcel.writeInt(z ? 1 : 0);
        b.v.c.a0(parcel, 2, this.f2987c, false);
        b.v.c.X0(parcel, iD0);
    }
}
