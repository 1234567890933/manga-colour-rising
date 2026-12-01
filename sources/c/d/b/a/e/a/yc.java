package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yc extends tc2 implements ad {
    public yc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // c.d.b.a.e.a.ad
    public final jd B() {
        jd jdVar;
        Parcel parcelH0 = h0(16, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            jdVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            jdVar = iInterfaceQueryLocalInterface instanceof jd ? (jd) iInterfaceQueryLocalInterface : new jd(strongBinder);
        }
        parcelH0.recycle();
        return jdVar;
    }

    @Override // c.d.b.a.e.a.ad
    public final a1 C() {
        Parcel parcelH0 = h0(26, X());
        a1 a1VarD3 = z0.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return a1VarD3;
    }

    @Override // c.d.b.a.e.a.ad
    public final gd F() {
        gd fdVar;
        Parcel parcelH0 = h0(36, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            fdVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            fdVar = iInterfaceQueryLocalInterface instanceof gd ? (gd) iInterfaceQueryLocalInterface : new fd(strongBinder);
        }
        parcelH0.recycle();
        return fdVar;
    }

    @Override // c.d.b.a.e.a.ad
    public final void G0(c.d.b.a.c.a aVar, p9 p9Var, List<t9> list) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, p9Var);
        parcelX.writeTypedList(list);
        J1(31, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void I0(c.d.b.a.c.a aVar, hs2 hs2Var, ds2 ds2Var, String str, String str2, ed edVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, hs2Var);
        vc2.b(parcelX, ds2Var);
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.d(parcelX, edVar);
        J1(6, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final gf J() {
        Parcel parcelH0 = h0(33, X());
        gf gfVar = (gf) vc2.a(parcelH0, gf.CREATOR);
        parcelH0.recycle();
        return gfVar;
    }

    @Override // c.d.b.a.e.a.ad
    public final void K1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, vi viVar, String str2) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, ds2Var);
        parcelX.writeString(null);
        vc2.d(parcelX, viVar);
        parcelX.writeString(str2);
        J1(10, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void L1(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(37, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void N1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, ed edVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, ds2Var);
        parcelX.writeString(str);
        vc2.d(parcelX, edVar);
        J1(28, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final boolean P() {
        Parcel parcelH0 = h0(22, X());
        ClassLoader classLoader = vc2.f7895a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.ad
    public final void R(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(21, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void R0(c.d.b.a.c.a aVar, vi viVar, List<String> list) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, viVar);
        parcelX.writeStringList(list);
        J1(23, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void S2(c.d.b.a.c.a aVar, ds2 ds2Var, String str, String str2, ed edVar, b5 b5Var, List<String> list) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, ds2Var);
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.d(parcelX, edVar);
        vc2.b(parcelX, b5Var);
        parcelX.writeStringList(list);
        J1(14, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void Y2(c.d.b.a.c.a aVar, ds2 ds2Var, String str, ed edVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, ds2Var);
        parcelX.writeString(str);
        vc2.d(parcelX, edVar);
        J1(32, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final md a2() {
        md kdVar;
        Parcel parcelH0 = h0(27, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            kdVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            kdVar = iInterfaceQueryLocalInterface instanceof md ? (md) iInterfaceQueryLocalInterface : new kd(strongBinder);
        }
        parcelH0.recycle();
        return kdVar;
    }

    @Override // c.d.b.a.e.a.ad
    public final c.d.b.a.c.a d() {
        return c.a.a.a.a.n(h0(2, X()));
    }

    @Override // c.d.b.a.e.a.ad
    public final void f() {
        J1(4, X());
    }

    @Override // c.d.b.a.e.a.ad
    public final id g0() {
        id idVar;
        Parcel parcelH0 = h0(15, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            idVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            idVar = iInterfaceQueryLocalInterface instanceof id ? (id) iInterfaceQueryLocalInterface : new id(strongBinder);
        }
        parcelH0.recycle();
        return idVar;
    }

    @Override // c.d.b.a.e.a.ad
    public final void i() {
        J1(5, X());
    }

    @Override // c.d.b.a.e.a.ad
    public final gf j0() {
        Parcel parcelH0 = h0(34, X());
        gf gfVar = (gf) vc2.a(parcelH0, gf.CREATOR);
        parcelH0.recycle();
        return gfVar;
    }

    @Override // c.d.b.a.e.a.ad
    public final void k() {
        J1(8, X());
    }

    @Override // c.d.b.a.e.a.ad
    public final void k0(boolean z) {
        Parcel parcelX = X();
        ClassLoader classLoader = vc2.f7895a;
        parcelX.writeInt(z ? 1 : 0);
        J1(25, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void k3(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(30, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final boolean l() {
        Parcel parcelH0 = h0(13, X());
        ClassLoader classLoader = vc2.f7895a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.ad
    public final void m() {
        J1(9, X());
    }

    @Override // c.d.b.a.e.a.ad
    public final void m1(c.d.b.a.c.a aVar, ds2 ds2Var, String str, String str2, ed edVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, ds2Var);
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.d(parcelX, edVar);
        J1(7, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void n() {
        J1(12, X());
    }

    @Override // c.d.b.a.e.a.ad
    public final void u2(c.d.b.a.c.a aVar, hs2 hs2Var, ds2 ds2Var, String str, String str2, ed edVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, hs2Var);
        vc2.b(parcelX, ds2Var);
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.d(parcelX, edVar);
        J1(35, parcelX);
    }

    @Override // c.d.b.a.e.a.ad
    public final void y3(ds2 ds2Var, String str) {
        Parcel parcelX = X();
        vc2.b(parcelX, ds2Var);
        parcelX.writeString(str);
        J1(11, parcelX);
    }
}
