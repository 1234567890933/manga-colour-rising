package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class se extends tc2 implements ue {
    public se(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // c.d.b.a.e.a.ue
    public final boolean B2(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        Parcel parcelH0 = h0(17, parcelX);
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.ue
    public final void C2(c.d.b.a.c.a aVar, String str, Bundle bundle, Bundle bundle2, hs2 hs2Var, xe xeVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        parcelX.writeString(str);
        vc2.b(parcelX, bundle);
        vc2.b(parcelX, bundle2);
        vc2.b(parcelX, hs2Var);
        vc2.d(parcelX, xeVar);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.a.ue
    public final void D0(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, ke keVar, ed edVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.b(parcelX, ds2Var);
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, keVar);
        vc2.d(parcelX, edVar);
        J1(14, parcelX);
    }

    @Override // c.d.b.a.e.a.ue
    public final void E0(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, he heVar, ed edVar, hs2 hs2Var) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.b(parcelX, ds2Var);
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, heVar);
        vc2.d(parcelX, edVar);
        vc2.b(parcelX, hs2Var);
        J1(13, parcelX);
    }

    @Override // c.d.b.a.e.a.ue
    public final void E1(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, ne neVar, ed edVar, b5 b5Var) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.b(parcelX, ds2Var);
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, neVar);
        vc2.d(parcelX, edVar);
        vc2.b(parcelX, b5Var);
        J1(22, parcelX);
    }

    @Override // c.d.b.a.e.a.ue
    public final boolean P0(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        Parcel parcelH0 = h0(15, parcelX);
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.ue
    public final void U(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        J1(19, parcelX);
    }

    @Override // c.d.b.a.e.a.ue
    public final void b1(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, he heVar, ed edVar, hs2 hs2Var) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.b(parcelX, ds2Var);
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, heVar);
        vc2.d(parcelX, edVar);
        vc2.b(parcelX, hs2Var);
        J1(21, parcelX);
    }

    @Override // c.d.b.a.e.a.ue
    public final gf d() {
        Parcel parcelH0 = h0(2, X());
        gf gfVar = (gf) vc2.a(parcelH0, gf.CREATOR);
        parcelH0.recycle();
        return gfVar;
    }

    @Override // c.d.b.a.e.a.ue
    public final a1 f() {
        Parcel parcelH0 = h0(5, X());
        a1 a1VarD3 = z0.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return a1VarD3;
    }

    @Override // c.d.b.a.e.a.ue
    public final gf g() {
        Parcel parcelH0 = h0(3, X());
        gf gfVar = (gf) vc2.a(parcelH0, gf.CREATOR);
        parcelH0.recycle();
        return gfVar;
    }

    @Override // c.d.b.a.e.a.ue
    public final void m2(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, re reVar, ed edVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.b(parcelX, ds2Var);
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, reVar);
        vc2.d(parcelX, edVar);
        J1(16, parcelX);
    }

    @Override // c.d.b.a.e.a.ue
    public final void p3(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, re reVar, ed edVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.b(parcelX, ds2Var);
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, reVar);
        vc2.d(parcelX, edVar);
        J1(20, parcelX);
    }

    @Override // c.d.b.a.e.a.ue
    public final void z1(String str, String str2, ds2 ds2Var, c.d.b.a.c.a aVar, ne neVar, ed edVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.b(parcelX, ds2Var);
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, neVar);
        vc2.d(parcelX, edVar);
        J1(18, parcelX);
    }
}
