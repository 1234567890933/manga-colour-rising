package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class s extends uc2 implements t {
    public s() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        IInterface iInterfaceA;
        Parcelable parcelableP;
        String strZ;
        int i3;
        boolean zY1;
        g eVar = null;
        f0 d0Var = null;
        j hVar = null;
        v0 t0Var = null;
        xm2 wm2Var = null;
        w vVar = null;
        qi piVar = null;
        c0 c0Var = null;
        d cVar = null;
        o3 n3Var = null;
        wg vgVar = null;
        ug tgVar = null;
        y xVar = null;
        switch (i) {
            case 1:
                iInterfaceA = a();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceA);
                return true;
            case 2:
                b();
                parcel2.writeNoException();
                return true;
            case 3:
                zY1 = Y1();
                parcel2.writeNoException();
                ClassLoader classLoader = vc2.f7895a;
                i3 = zY1;
                parcel2.writeInt(i3);
                return true;
            case 4:
                boolean zT = T((ds2) vc2.a(parcel, ds2.CREATOR));
                parcel2.writeNoException();
                i3 = zT;
                parcel2.writeInt(i3);
                return true;
            case 5:
                d();
                parcel2.writeNoException();
                return true;
            case 6:
                g();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    eVar = iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new e(strongBinder);
                }
                U2(eVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    xVar = iInterfaceQueryLocalInterface2 instanceof y ? (y) iInterfaceQueryLocalInterface2 : new x(strongBinder2);
                }
                s3(xVar);
                parcel2.writeNoException();
                return true;
            case 9:
                k();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                m();
                parcel2.writeNoException();
                return true;
            case 12:
                parcelableP = p();
                parcel2.writeNoException();
                vc2.c(parcel2, parcelableP);
                return true;
            case 13:
                E2((hs2) vc2.a(parcel, hs2.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener");
                    tgVar = iInterfaceQueryLocalInterface3 instanceof ug ? (ug) iInterfaceQueryLocalInterface3 : new tg(strongBinder3);
                }
                V2(tgVar);
                parcel2.writeNoException();
                return true;
            case 15:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IPlayStorePurchaseListener");
                    vgVar = iInterfaceQueryLocalInterface4 instanceof wg ? (wg) iInterfaceQueryLocalInterface4 : new vg(strongBinder4);
                }
                J2(vgVar, parcel.readString());
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                strZ = z();
                parcel2.writeNoException();
                parcel2.writeString(strZ);
                return true;
            case 19:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
                    n3Var = iInterfaceQueryLocalInterface5 instanceof o3 ? (o3) iInterfaceQueryLocalInterface5 : new n3(strongBinder5);
                }
                y0(n3Var);
                parcel2.writeNoException();
                return true;
            case ModuleDescriptor.MODULE_VERSION /* 20 */:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    cVar = iInterfaceQueryLocalInterface6 instanceof d ? (d) iInterfaceQueryLocalInterface6 : new c(strongBinder6);
                }
                r2(cVar);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    c0Var = iInterfaceQueryLocalInterface7 instanceof c0 ? (c0) iInterfaceQueryLocalInterface7 : new c0(strongBinder7);
                }
                n2(c0Var);
                parcel2.writeNoException();
                return true;
            case 22:
                ClassLoader classLoader2 = vc2.f7895a;
                f1(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 23:
                zY1 = Q();
                parcel2.writeNoException();
                ClassLoader classLoader3 = vc2.f7895a;
                i3 = zY1;
                parcel2.writeInt(i3);
                return true;
            case 24:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    piVar = iInterfaceQueryLocalInterface8 instanceof qi ? (qi) iInterfaceQueryLocalInterface8 : new pi(strongBinder8);
                }
                B3(piVar);
                parcel2.writeNoException();
                return true;
            case 25:
                l2(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 26:
                iInterfaceA = O();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceA);
                return true;
            case 29:
                T0((d2) vc2.a(parcel, d2.CREATOR));
                parcel2.writeNoException();
                return true;
            case 30:
                h2((e1) vc2.a(parcel, e1.CREATOR));
                parcel2.writeNoException();
                return true;
            case 31:
                strZ = q();
                parcel2.writeNoException();
                parcel2.writeString(strZ);
                return true;
            case 32:
                iInterfaceA = y();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceA);
                return true;
            case 33:
                iInterfaceA = A();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceA);
                return true;
            case 34:
                ClassLoader classLoader4 = vc2.f7895a;
                m0(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 35:
                strZ = r();
                parcel2.writeNoException();
                parcel2.writeString(strZ);
                return true;
            case 36:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    vVar = iInterfaceQueryLocalInterface9 instanceof w ? (w) iInterfaceQueryLocalInterface9 : new v(strongBinder9);
                }
                p1(vVar);
                parcel2.writeNoException();
                return true;
            case 37:
                parcelableP = j();
                parcel2.writeNoException();
                vc2.c(parcel2, parcelableP);
                return true;
            case 38:
                D1(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 39:
                a1((os2) vc2.a(parcel, os2.CREATOR));
                parcel2.writeNoException();
                return true;
            case 40:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
                    wm2Var = iInterfaceQueryLocalInterface10 instanceof xm2 ? (xm2) iInterfaceQueryLocalInterface10 : new wm2(strongBinder10);
                }
                x2(wm2Var);
                parcel2.writeNoException();
                return true;
            case 41:
                iInterfaceA = o();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceA);
                return true;
            case 42:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    t0Var = iInterfaceQueryLocalInterface11 instanceof v0 ? (v0) iInterfaceQueryLocalInterface11 : new t0(strongBinder11);
                }
                o0(t0Var);
                parcel2.writeNoException();
                return true;
            case 43:
                ds2 ds2Var = (ds2) vc2.a(parcel, ds2.CREATOR);
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    hVar = iInterfaceQueryLocalInterface12 instanceof j ? (j) iInterfaceQueryLocalInterface12 : new h(strongBinder12);
                }
                H1(ds2Var, hVar);
                parcel2.writeNoException();
                return true;
            case 44:
                X0(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    d0Var = iInterfaceQueryLocalInterface13 instanceof f0 ? (f0) iInterfaceQueryLocalInterface13 : new d0(strongBinder13);
                }
                F2(d0Var);
                parcel2.writeNoException();
                return true;
        }
    }
}
