package c.d.b.a.a.t;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.e.a.ul2;
import c.d.b.a.e.a.x;
import c.d.b.a.e.a.y;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class f extends c.d.b.a.b.i.k.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<f> CREATOR = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f2999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IBinder f3000d;

    public f(boolean z, IBinder iBinder, IBinder iBinder2) {
        y xVar;
        this.f2998b = z;
        if (iBinder != null) {
            int i = ul2.f7735c;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            xVar = iInterfaceQueryLocalInterface instanceof y ? (y) iInterfaceQueryLocalInterface : new x(iBinder);
        } else {
            xVar = null;
        }
        this.f2999c = xVar;
        this.f3000d = iBinder2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        boolean z = this.f2998b;
        parcel.writeInt(262145);
        parcel.writeInt(z ? 1 : 0);
        y yVar = this.f2999c;
        b.v.c.a0(parcel, 2, yVar == null ? null : yVar.asBinder(), false);
        b.v.c.a0(parcel, 3, this.f3000d, false);
        b.v.c.X0(parcel, iD0);
    }
}
