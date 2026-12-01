package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class dh extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<dh> CREATOR = new eh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f4107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, WeakReference<View>> f4108c;

    public dh(IBinder iBinder, IBinder iBinder2) {
        this.f4107b = (View) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder));
        this.f4108c = (Map) c.d.b.a.c.b.J1(c.d.b.a.c.a.AbstractBinderC0082a.h0(iBinder2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.a0(parcel, 1, new c.d.b.a.c.b(this.f4107b), false);
        b.v.c.a0(parcel, 2, new c.d.b.a.c.b(this.f4108c), false);
        b.v.c.X0(parcel, iD0);
    }
}
