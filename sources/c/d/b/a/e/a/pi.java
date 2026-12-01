package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class pi extends tc2 implements qi {
    public pi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
    }

    @Override // c.d.b.a.e.a.qi
    public final void L0(mi miVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, miVar);
        J1(5, parcelX);
    }

    @Override // c.d.b.a.e.a.qi
    public final void c() {
        J1(1, X());
    }

    @Override // c.d.b.a.e.a.qi
    public final void c0(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(7, parcelX);
    }

    @Override // c.d.b.a.e.a.qi
    public final void d() {
        J1(2, X());
    }

    @Override // c.d.b.a.e.a.qi
    public final void f() {
        J1(4, X());
    }

    @Override // c.d.b.a.e.a.qi
    public final void g() {
        J1(3, X());
    }

    @Override // c.d.b.a.e.a.qi
    public final void h() {
        J1(6, X());
    }

    @Override // c.d.b.a.e.a.qi
    public final void k() {
        J1(8, X());
    }
}
