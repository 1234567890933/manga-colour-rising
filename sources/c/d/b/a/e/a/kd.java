package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kd extends tc2 implements md {
    public kd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    @Override // c.d.b.a.e.a.md
    public final float C() {
        Parcel parcelH0 = h0(25, X());
        float f = parcelH0.readFloat();
        parcelH0.recycle();
        return f;
    }

    @Override // c.d.b.a.e.a.md
    public final float Q() {
        Parcel parcelH0 = h0(24, X());
        float f = parcelH0.readFloat();
        parcelH0.recycle();
        return f;
    }

    @Override // c.d.b.a.e.a.md
    public final void R(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(20, parcelX);
    }

    @Override // c.d.b.a.e.a.md
    public final String c() {
        Parcel parcelH0 = h0(2, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.md
    public final List d() {
        Parcel parcelH0 = h0(3, X());
        ArrayList arrayList = parcelH0.readArrayList(vc2.f7895a);
        parcelH0.recycle();
        return arrayList;
    }

    @Override // c.d.b.a.e.a.md
    public final l5 f() {
        Parcel parcelH0 = h0(5, X());
        l5 l5VarD3 = y4.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return l5VarD3;
    }

    @Override // c.d.b.a.e.a.md
    public final String g() {
        Parcel parcelH0 = h0(4, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.md
    public final String h() {
        Parcel parcelH0 = h0(7, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.md
    public final String i() {
        Parcel parcelH0 = h0(6, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.md
    public final double j() {
        Parcel parcelH0 = h0(8, X());
        double d2 = parcelH0.readDouble();
        parcelH0.recycle();
        return d2;
    }

    @Override // c.d.b.a.e.a.md
    public final String k() {
        Parcel parcelH0 = h0(9, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.md
    public final c.d.b.a.c.a l() {
        return c.a.a.a.a.n(h0(14, X()));
    }

    @Override // c.d.b.a.e.a.md
    public final void l1(c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2, c.d.b.a.c.a aVar3) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, aVar2);
        vc2.d(parcelX, aVar3);
        J1(21, parcelX);
    }

    @Override // c.d.b.a.e.a.md
    public final String m() {
        Parcel parcelH0 = h0(10, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.md
    public final c.d.b.a.c.a n() {
        return c.a.a.a.a.n(h0(13, X()));
    }

    @Override // c.d.b.a.e.a.md
    public final boolean o() {
        Parcel parcelH0 = h0(17, X());
        ClassLoader classLoader = vc2.f7895a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.md
    public final void o2(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(22, parcelX);
    }

    @Override // c.d.b.a.e.a.md
    public final a1 p() {
        Parcel parcelH0 = h0(11, X());
        a1 a1VarD3 = z0.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return a1VarD3;
    }

    @Override // c.d.b.a.e.a.md
    public final boolean q() {
        Parcel parcelH0 = h0(18, X());
        ClassLoader classLoader = vc2.f7895a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.md
    public final Bundle r() {
        Parcel parcelH0 = h0(16, X());
        Bundle bundle = (Bundle) vc2.a(parcelH0, Bundle.CREATOR);
        parcelH0.recycle();
        return bundle;
    }

    @Override // c.d.b.a.e.a.md
    public final f5 u() {
        Parcel parcelH0 = h0(12, X());
        f5 f5VarD3 = e5.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return f5VarD3;
    }

    @Override // c.d.b.a.e.a.md
    public final float v() {
        Parcel parcelH0 = h0(23, X());
        float f = parcelH0.readFloat();
        parcelH0.recycle();
        return f;
    }

    @Override // c.d.b.a.e.a.md
    public final void y() {
        J1(19, X());
    }

    @Override // c.d.b.a.e.a.md
    public final c.d.b.a.c.a z() {
        return c.a.a.a.a.n(h0(15, X()));
    }
}
