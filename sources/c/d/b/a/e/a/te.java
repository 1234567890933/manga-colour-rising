package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class te extends uc2 implements ue {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7467b = 0;

    public te() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [c.d.b.a.e.a.ne] */
    /* JADX WARN: Type inference failed for: r10v5, types: [c.d.b.a.e.a.re] */
    /* JADX WARN: Type inference failed for: r11v0, types: [c.d.b.a.e.a.xe] */
    /* JADX WARN: Type inference failed for: r14v0, types: [c.d.b.a.e.a.ke] */
    /* JADX WARN: Type inference failed for: r14v1, types: [c.d.b.a.e.a.re] */
    /* JADX WARN: Type inference failed for: r14v2, types: [c.d.b.a.e.a.ne] */
    /* JADX WARN: Type inference failed for: r16v1, types: [c.d.b.a.e.a.ff] */
    /* JADX WARN: Type inference failed for: r17v2, types: [c.d.b.a.e.a.ff] */
    /* JADX WARN: Type inference failed for: r21v0, types: [c.d.b.a.e.a.he] */
    /* JADX WARN: Type inference failed for: r22v1, types: [c.d.b.a.e.a.he] */
    /* JADX WARN: Type inference failed for: r5v14, types: [c.d.b.a.e.a.ff] */
    /* JADX WARN: Type inference failed for: r5v2, types: [c.d.b.a.e.a.ff] */
    /* JADX WARN: Type inference failed for: r5v20, types: [c.d.b.a.e.a.ff] */
    /* JADX WARN: Type inference failed for: r9v3, types: [c.d.b.a.e.a.ff] */
    /* JADX WARN: Type inference failed for: r9v5, types: [c.d.b.a.e.a.ff] */
    /* JADX WARN: Type inference failed for: r9v9, types: [c.d.b.a.e.a.ff] */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        IInterface veVar = null;
        if (i != 1) {
            if (i == 2) {
                ((ff) this).d();
                throw null;
            }
            if (i == 3) {
                ((ff) this).g();
                throw null;
            }
            if (i == 5) {
                a1 a1VarF = ((ff) this).f();
                parcel2.writeNoException();
                vc2.d(parcel2, a1VarF);
            } else if (i == 10) {
                c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
            } else if (i != 11) {
                switch (i) {
                    case 13:
                        String string = parcel.readString();
                        String string2 = parcel.readString();
                        ds2 ds2Var = (ds2) vc2.a(parcel, ds2.CREATOR);
                        c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                        IBinder strongBinder = parcel.readStrongBinder();
                        if (strongBinder != null) {
                            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                            veVar = iInterfaceQueryLocalInterface instanceof he ? (he) iInterfaceQueryLocalInterface : new fe(strongBinder);
                        }
                        ((ff) this).E0(string, string2, ds2Var, aVarH0, veVar, dd.D3(parcel.readStrongBinder()), (hs2) vc2.a(parcel, hs2.CREATOR));
                        break;
                    case 14:
                        String string3 = parcel.readString();
                        String string4 = parcel.readString();
                        ds2 ds2Var2 = (ds2) vc2.a(parcel, ds2.CREATOR);
                        c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                        IBinder strongBinder2 = parcel.readStrongBinder();
                        if (strongBinder2 != null) {
                            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                            veVar = iInterfaceQueryLocalInterface2 instanceof ke ? (ke) iInterfaceQueryLocalInterface2 : new ie(strongBinder2);
                        }
                        ((ff) this).D0(string3, string4, ds2Var2, aVarH1, veVar, dd.D3(parcel.readStrongBinder()));
                        break;
                    case 15:
                    case 17:
                        c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                        parcel2.writeNoException();
                        ClassLoader classLoader = vc2.f7895a;
                        parcel2.writeInt(0);
                        break;
                    case 16:
                        String string5 = parcel.readString();
                        String string6 = parcel.readString();
                        ds2 ds2Var3 = (ds2) vc2.a(parcel, ds2.CREATOR);
                        c.d.b.a.c.a aVarH2 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                        IBinder strongBinder3 = parcel.readStrongBinder();
                        if (strongBinder3 != null) {
                            IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                            veVar = iInterfaceQueryLocalInterface3 instanceof re ? (re) iInterfaceQueryLocalInterface3 : new oe(strongBinder3);
                        }
                        ((ff) this).m2(string5, string6, ds2Var3, aVarH2, veVar, dd.D3(parcel.readStrongBinder()));
                        break;
                    case 18:
                        String string7 = parcel.readString();
                        String string8 = parcel.readString();
                        ds2 ds2Var4 = (ds2) vc2.a(parcel, ds2.CREATOR);
                        c.d.b.a.c.a aVarH3 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                        IBinder strongBinder4 = parcel.readStrongBinder();
                        if (strongBinder4 != null) {
                            IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                            veVar = iInterfaceQueryLocalInterface4 instanceof ne ? (ne) iInterfaceQueryLocalInterface4 : new le(strongBinder4);
                        }
                        ((ff) this).E1(string7, string8, ds2Var4, aVarH3, veVar, dd.D3(parcel.readStrongBinder()), null);
                        break;
                    case 19:
                        ((ff) this).f4537d = parcel.readString();
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 20 */:
                        String string9 = parcel.readString();
                        String string10 = parcel.readString();
                        ds2 ds2Var5 = (ds2) vc2.a(parcel, ds2.CREATOR);
                        c.d.b.a.c.a aVarH4 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                        IBinder strongBinder5 = parcel.readStrongBinder();
                        if (strongBinder5 != null) {
                            IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                            veVar = iInterfaceQueryLocalInterface5 instanceof re ? (re) iInterfaceQueryLocalInterface5 : new oe(strongBinder5);
                        }
                        ((ff) this).p3(string9, string10, ds2Var5, aVarH4, veVar, dd.D3(parcel.readStrongBinder()));
                        break;
                    case 21:
                        String string11 = parcel.readString();
                        String string12 = parcel.readString();
                        ds2 ds2Var6 = (ds2) vc2.a(parcel, ds2.CREATOR);
                        c.d.b.a.c.a aVarH5 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                        IBinder strongBinder6 = parcel.readStrongBinder();
                        if (strongBinder6 != null) {
                            IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                            veVar = iInterfaceQueryLocalInterface6 instanceof he ? (he) iInterfaceQueryLocalInterface6 : new fe(strongBinder6);
                        }
                        ((ff) this).b1(string11, string12, ds2Var6, aVarH5, veVar, dd.D3(parcel.readStrongBinder()), (hs2) vc2.a(parcel, hs2.CREATOR));
                        break;
                    case 22:
                        String string13 = parcel.readString();
                        String string14 = parcel.readString();
                        ds2 ds2Var7 = (ds2) vc2.a(parcel, ds2.CREATOR);
                        c.d.b.a.c.a aVarH6 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                        IBinder strongBinder7 = parcel.readStrongBinder();
                        if (strongBinder7 != null) {
                            IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                            veVar = iInterfaceQueryLocalInterface7 instanceof ne ? (ne) iInterfaceQueryLocalInterface7 : new le(strongBinder7);
                        }
                        ((ff) this).E1(string13, string14, ds2Var7, aVarH6, veVar, dd.D3(parcel.readStrongBinder()), (b5) vc2.a(parcel, b5.CREATOR));
                        break;
                    default:
                        return false;
                }
            } else {
                parcel.createStringArray();
            }
            return true;
        }
        c.d.b.a.c.a aVarH7 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
        String string15 = parcel.readString();
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) vc2.a(parcel, creator);
        Bundle bundle2 = (Bundle) vc2.a(parcel, creator);
        hs2 hs2Var = (hs2) vc2.a(parcel, hs2.CREATOR);
        IBinder strongBinder8 = parcel.readStrongBinder();
        if (strongBinder8 != null) {
            IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
            veVar = iInterfaceQueryLocalInterface8 instanceof xe ? (xe) iInterfaceQueryLocalInterface8 : new ve(strongBinder8);
        }
        ((ff) this).C2(aVarH7, string15, bundle, bundle2, hs2Var, veVar);
        parcel2.writeNoException();
        return true;
    }
}
