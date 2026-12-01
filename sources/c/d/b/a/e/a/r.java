package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class r extends tc2 implements t {
    public r(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // c.d.b.a.e.a.t
    public final void E2(hs2 hs2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, hs2Var);
        J1(13, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final void F2(f0 f0Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, f0Var);
        J1(45, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final void H1(ds2 ds2Var, j jVar) {
        Parcel parcelX = X();
        vc2.b(parcelX, ds2Var);
        vc2.d(parcelX, jVar);
        J1(43, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final a1 O() {
        a1 y0Var;
        Parcel parcelH0 = h0(26, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            y0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            y0Var = iInterfaceQueryLocalInterface instanceof a1 ? (a1) iInterfaceQueryLocalInterface : new y0(strongBinder);
        }
        parcelH0.recycle();
        return y0Var;
    }

    @Override // c.d.b.a.e.a.t
    public final boolean T(ds2 ds2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, ds2Var);
        Parcel parcelH0 = h0(4, parcelX);
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.t
    public final void T0(d2 d2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, d2Var);
        J1(29, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final void U2(g gVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, gVar);
        J1(7, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final void X0(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(44, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final c.d.b.a.c.a a() {
        return c.a.a.a.a.n(h0(1, X()));
    }

    @Override // c.d.b.a.e.a.t
    public final void b() {
        J1(2, X());
    }

    @Override // c.d.b.a.e.a.t
    public final void d() {
        J1(5, X());
    }

    @Override // c.d.b.a.e.a.t
    public final void f1(boolean z) {
        Parcel parcelX = X();
        ClassLoader classLoader = vc2.f7895a;
        parcelX.writeInt(z ? 1 : 0);
        J1(22, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final void g() {
        J1(6, X());
    }

    @Override // c.d.b.a.e.a.t
    public final void m0(boolean z) {
        Parcel parcelX = X();
        ClassLoader classLoader = vc2.f7895a;
        parcelX.writeInt(z ? 1 : 0);
        J1(34, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final x0 o() {
        x0 w0Var;
        Parcel parcelH0 = h0(41, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            w0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            w0Var = iInterfaceQueryLocalInterface instanceof x0 ? (x0) iInterfaceQueryLocalInterface : new w0(strongBinder);
        }
        parcelH0.recycle();
        return w0Var;
    }

    @Override // c.d.b.a.e.a.t
    public final void o0(v0 v0Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, v0Var);
        J1(42, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final hs2 p() {
        Parcel parcelH0 = h0(12, X());
        hs2 hs2Var = (hs2) vc2.a(parcelH0, hs2.CREATOR);
        parcelH0.recycle();
        return hs2Var;
    }

    @Override // c.d.b.a.e.a.t
    public final String q() {
        Parcel parcelH0 = h0(31, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.t
    public final void r2(d dVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, dVar);
        J1(20, parcelX);
    }

    @Override // c.d.b.a.e.a.t
    public final void s3(y yVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, yVar);
        J1(8, parcelX);
    }
}
