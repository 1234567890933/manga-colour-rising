package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends tc2 implements d1 {
    public b1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // c.d.b.a.e.a.d1
    public final void c() {
        J1(1, X());
    }

    @Override // c.d.b.a.e.a.d1
    public final void d() {
        J1(2, X());
    }

    @Override // c.d.b.a.e.a.d1
    public final void f() {
        J1(4, X());
    }

    @Override // c.d.b.a.e.a.d1
    public final void g() {
        J1(3, X());
    }

    @Override // c.d.b.a.e.a.d1
    public final void g1(boolean z) {
        Parcel parcelX = X();
        ClassLoader classLoader = vc2.f7895a;
        parcelX.writeInt(z ? 1 : 0);
        J1(5, parcelX);
    }
}
