package c.d.b.a.f.b;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m3 extends c.d.b.a.e.d.a implements k3 {
    public m3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // c.d.b.a.f.b.k3
    public final byte[] B0(p pVar, String str) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, pVar);
        parcelX.writeString(str);
        Parcel parcelH0 = h0(9, parcelX);
        byte[] bArrCreateByteArray = parcelH0.createByteArray();
        parcelH0.recycle();
        return bArrCreateByteArray;
    }

    @Override // c.d.b.a.f.b.k3
    public final void C0(ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, baVar);
        J1(20, parcelX);
    }

    @Override // c.d.b.a.f.b.k3
    public final void W2(long j, String str, String str2, String str3) {
        Parcel parcelX = X();
        parcelX.writeLong(j);
        parcelX.writeString(str);
        parcelX.writeString(str2);
        parcelX.writeString(str3);
        J1(10, parcelX);
    }

    @Override // c.d.b.a.f.b.k3
    public final void Z2(v9 v9Var, ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, v9Var);
        c.d.b.a.e.d.v.c(parcelX, baVar);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.f.b.k3
    public final void d3(ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, baVar);
        J1(18, parcelX);
    }

    @Override // c.d.b.a.f.b.k3
    public final List<na> e3(String str, String str2, String str3) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        parcelX.writeString(str3);
        Parcel parcelH0 = h0(17, parcelX);
        ArrayList arrayListCreateTypedArrayList = parcelH0.createTypedArrayList(na.CREATOR);
        parcelH0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // c.d.b.a.f.b.k3
    public final void h3(na naVar, ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, naVar);
        c.d.b.a.e.d.v.c(parcelX, baVar);
        J1(12, parcelX);
    }

    @Override // c.d.b.a.f.b.k3
    public final void j2(p pVar, ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, pVar);
        c.d.b.a.e.d.v.c(parcelX, baVar);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.f.b.k3
    public final List<na> j3(String str, String str2, ba baVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        c.d.b.a.e.d.v.c(parcelX, baVar);
        Parcel parcelH0 = h0(16, parcelX);
        ArrayList arrayListCreateTypedArrayList = parcelH0.createTypedArrayList(na.CREATOR);
        parcelH0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // c.d.b.a.f.b.k3
    public final String k2(ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, baVar);
        Parcel parcelH0 = h0(11, parcelX);
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.f.b.k3
    public final List<v9> n0(String str, String str2, boolean z, ba baVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        ClassLoader classLoader = c.d.b.a.e.d.v.f9206a;
        parcelX.writeInt(z ? 1 : 0);
        c.d.b.a.e.d.v.c(parcelX, baVar);
        Parcel parcelH0 = h0(14, parcelX);
        ArrayList arrayListCreateTypedArrayList = parcelH0.createTypedArrayList(v9.CREATOR);
        parcelH0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // c.d.b.a.f.b.k3
    public final void n1(ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, baVar);
        J1(6, parcelX);
    }

    @Override // c.d.b.a.f.b.k3
    public final void r0(ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, baVar);
        J1(4, parcelX);
    }

    @Override // c.d.b.a.f.b.k3
    public final List<v9> r1(String str, String str2, String str3, boolean z) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        parcelX.writeString(str3);
        ClassLoader classLoader = c.d.b.a.e.d.v.f9206a;
        parcelX.writeInt(z ? 1 : 0);
        Parcel parcelH0 = h0(15, parcelX);
        ArrayList arrayListCreateTypedArrayList = parcelH0.createTypedArrayList(v9.CREATOR);
        parcelH0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // c.d.b.a.f.b.k3
    public final void s2(Bundle bundle, ba baVar) {
        Parcel parcelX = X();
        c.d.b.a.e.d.v.c(parcelX, bundle);
        c.d.b.a.e.d.v.c(parcelX, baVar);
        J1(19, parcelX);
    }
}
