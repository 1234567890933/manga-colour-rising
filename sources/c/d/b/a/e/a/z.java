package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class z extends tc2 implements b0 {
    public z(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // c.d.b.a.e.a.b0
    public final t A1(c.d.b.a.c.a aVar, hs2 hs2Var, String str, xc xcVar, int i) {
        t rVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, hs2Var);
        parcelX.writeString(str);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(2, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            rVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            rVar = iInterfaceQueryLocalInterface instanceof t ? (t) iInterfaceQueryLocalInterface : new r(strongBinder);
        }
        parcelH0.recycle();
        return rVar;
    }

    @Override // c.d.b.a.e.a.b0
    public final t H0(c.d.b.a.c.a aVar, hs2 hs2Var, String str, xc xcVar, int i) {
        t rVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, hs2Var);
        parcelX.writeString(str);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(1, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            rVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            rVar = iInterfaceQueryLocalInterface instanceof t ? (t) iInterfaceQueryLocalInterface : new r(strongBinder);
        }
        parcelH0.recycle();
        return rVar;
    }

    @Override // c.d.b.a.e.a.b0
    public final og M(c.d.b.a.c.a aVar) {
        og mgVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        Parcel parcelH0 = h0(8, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        int i = ng.f6257b;
        if (strongBinder == null) {
            mgVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            mgVar = iInterfaceQueryLocalInterface instanceof og ? (og) iInterfaceQueryLocalInterface : new mg(strongBinder);
        }
        parcelH0.recycle();
        return mgVar;
    }

    @Override // c.d.b.a.e.a.b0
    public final t N0(c.d.b.a.c.a aVar, hs2 hs2Var, String str, int i) {
        t rVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, hs2Var);
        parcelX.writeString(str);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(10, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            rVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            rVar = iInterfaceQueryLocalInterface instanceof t ? (t) iInterfaceQueryLocalInterface : new r(strongBinder);
        }
        parcelH0.recycle();
        return rVar;
    }

    @Override // c.d.b.a.e.a.b0
    public final p V0(c.d.b.a.c.a aVar, String str, xc xcVar, int i) {
        p nVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        parcelX.writeString(str);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(3, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            nVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            nVar = iInterfaceQueryLocalInterface instanceof p ? (p) iInterfaceQueryLocalInterface : new n(strongBinder);
        }
        parcelH0.recycle();
        return nVar;
    }

    @Override // c.d.b.a.e.a.b0
    public final bg g2(c.d.b.a.c.a aVar, xc xcVar, int i) {
        bg zfVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(15, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        int i2 = ag.f3478b;
        if (strongBinder == null) {
            zfVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            zfVar = iInterfaceQueryLocalInterface instanceof bg ? (bg) iInterfaceQueryLocalInterface : new zf(strongBinder);
        }
        parcelH0.recycle();
        return zfVar;
    }

    @Override // c.d.b.a.e.a.b0
    public final p5 w0(c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2) {
        p5 n5Var;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, aVar2);
        Parcel parcelH0 = h0(5, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        int i = o5.f6412b;
        if (strongBinder == null) {
            n5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
            n5Var = iInterfaceQueryLocalInterface instanceof p5 ? (p5) iInterfaceQueryLocalInterface : new n5(strongBinder);
        }
        parcelH0.recycle();
        return n5Var;
    }

    @Override // c.d.b.a.e.a.b0
    public final ll w1(c.d.b.a.c.a aVar, xc xcVar, int i) {
        ll hlVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(14, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        int i2 = kl.f5667b;
        if (strongBinder == null) {
            hlVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            hlVar = iInterfaceQueryLocalInterface instanceof ll ? (ll) iInterfaceQueryLocalInterface : new hl(strongBinder);
        }
        parcelH0.recycle();
        return hlVar;
    }
}
