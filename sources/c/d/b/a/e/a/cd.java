package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class cd extends tc2 implements ed {
    public cd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    @Override // c.d.b.a.e.a.ed
    public final void D2(String str, String str2) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        J1(9, parcelX);
    }

    @Override // c.d.b.a.e.a.ed
    public final void H2(wi wiVar) {
        throw null;
    }

    @Override // c.d.b.a.e.a.ed
    public final void K0(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(23, parcelX);
    }

    @Override // c.d.b.a.e.a.ed
    public final void Q0(z5 z5Var, String str) {
        Parcel parcelX = X();
        vc2.d(parcelX, z5Var);
        parcelX.writeString(str);
        J1(10, parcelX);
    }

    @Override // c.d.b.a.e.a.ed
    public final void Z0(aj ajVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, ajVar);
        J1(16, parcelX);
    }

    @Override // c.d.b.a.e.a.ed
    public final void c() {
        J1(1, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void d() {
        J1(2, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void e0(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(3, parcelX);
    }

    @Override // c.d.b.a.e.a.ed
    public final void f() {
        J1(4, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void h() {
        J1(6, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void i() {
        J1(5, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void i2(int i) {
        throw null;
    }

    @Override // c.d.b.a.e.a.ed
    public final void j() {
        J1(8, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void l() {
        J1(15, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void o() {
        J1(18, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void p() {
        J1(11, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void q() {
        J1(20, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void q2(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        J1(21, parcelX);
    }

    @Override // c.d.b.a.e.a.ed
    public final void t3(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(24, parcelX);
    }

    @Override // c.d.b.a.e.a.ed
    public final void u() {
        J1(13, X());
    }

    @Override // c.d.b.a.e.a.ed
    public final void u3(int i, String str) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        parcelX.writeString(str);
        J1(22, parcelX);
    }
}
