package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends uc2 implements p {
    public o() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        l6 j6Var;
        g eVar = null;
        ca baVar = null;
        r6 p6Var = null;
        o6 n6Var = null;
        c0 c0Var = null;
        i6 g6Var = null;
        f6 e6Var = null;
        d6 c6Var = null;
        switch (i) {
            case 1:
                m mVarC = c();
                parcel2.writeNoException();
                vc2.d(parcel2, mVarC);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    eVar = iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new e(strongBinder);
                }
                C1(eVar);
                break;
            case 3:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
                    c6Var = iInterfaceQueryLocalInterface2 instanceof d6 ? (d6) iInterfaceQueryLocalInterface2 : new c6(strongBinder2);
                }
                f2(c6Var);
                break;
            case 4:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
                    e6Var = iInterfaceQueryLocalInterface3 instanceof f6 ? (f6) iInterfaceQueryLocalInterface3 : new e6(strongBinder3);
                }
                v3(e6Var);
                break;
            case 5:
                String string = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    j6Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
                    j6Var = iInterfaceQueryLocalInterface4 instanceof l6 ? (l6) iInterfaceQueryLocalInterface4 : new j6(strongBinder4);
                }
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
                    g6Var = iInterfaceQueryLocalInterface5 instanceof i6 ? (i6) iInterfaceQueryLocalInterface5 : new g6(strongBinder5);
                }
                X1(string, j6Var, g6Var);
                break;
            case 6:
                r3((b5) vc2.a(parcel, b5.CREATOR));
                break;
            case 7:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    c0Var = iInterfaceQueryLocalInterface6 instanceof c0 ? (c0) iInterfaceQueryLocalInterface6 : new c0(strongBinder6);
                }
                c1(c0Var);
                break;
            case 8:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
                    n6Var = iInterfaceQueryLocalInterface7 instanceof o6 ? (o6) iInterfaceQueryLocalInterface7 : new n6(strongBinder7);
                }
                u1(n6Var, (hs2) vc2.a(parcel, hs2.CREATOR));
                break;
            case 9:
                w3((c.d.b.a.a.t.f) vc2.a(parcel, c.d.b.a.a.t.f.CREATOR));
                break;
            case 10:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
                    p6Var = iInterfaceQueryLocalInterface8 instanceof r6 ? (r6) iInterfaceQueryLocalInterface8 : new p6(strongBinder8);
                }
                O2(p6Var);
                break;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                m3((v9) vc2.a(parcel, v9.CREATOR));
                break;
            case 14:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
                    baVar = iInterfaceQueryLocalInterface9 instanceof ca ? (ca) iInterfaceQueryLocalInterface9 : new ba(strongBinder9);
                }
                y2(baVar);
                break;
            case 15:
                M2((c.d.b.a.a.t.a) vc2.a(parcel, c.d.b.a.a.t.a.CREATOR));
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
