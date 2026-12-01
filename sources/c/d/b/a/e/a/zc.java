package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class zc extends uc2 implements ad {
    public zc() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        IInterface iInterfaceD;
        Parcelable parcelableR;
        ed cdVar = null;
        ed cdVar2 = null;
        ed cdVar3 = null;
        p9 o9Var = null;
        ed cdVar4 = null;
        ed cdVar5 = null;
        ed cdVar6 = null;
        ed cdVar7 = null;
        ed cdVar8 = null;
        switch (i) {
            case 1:
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                hs2 hs2Var = (hs2) vc2.a(parcel, hs2.CREATOR);
                ds2 ds2Var = (ds2) vc2.a(parcel, ds2.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    cdVar = iInterfaceQueryLocalInterface instanceof ed ? (ed) iInterfaceQueryLocalInterface : new cd(strongBinder);
                }
                Q1(aVarH0, hs2Var, ds2Var, string, cdVar);
                parcel2.writeNoException();
                return true;
            case 2:
                iInterfaceD = d();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceD);
                return true;
            case 3:
                c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                ds2 ds2Var2 = (ds2) vc2.a(parcel, ds2.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    cdVar8 = iInterfaceQueryLocalInterface2 instanceof ed ? (ed) iInterfaceQueryLocalInterface2 : new cd(strongBinder2);
                }
                t1(aVarH1, ds2Var2, string2, cdVar8);
                parcel2.writeNoException();
                return true;
            case 4:
                f();
                parcel2.writeNoException();
                return true;
            case 5:
                i();
                parcel2.writeNoException();
                return true;
            case 6:
                c.d.b.a.c.a aVarH2 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                hs2 hs2Var2 = (hs2) vc2.a(parcel, hs2.CREATOR);
                ds2 ds2Var3 = (ds2) vc2.a(parcel, ds2.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    cdVar7 = iInterfaceQueryLocalInterface3 instanceof ed ? (ed) iInterfaceQueryLocalInterface3 : new cd(strongBinder3);
                }
                I0(aVarH2, hs2Var2, ds2Var3, string3, string4, cdVar7);
                parcel2.writeNoException();
                return true;
            case 7:
                c.d.b.a.c.a aVarH3 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                ds2 ds2Var4 = (ds2) vc2.a(parcel, ds2.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    cdVar6 = iInterfaceQueryLocalInterface4 instanceof ed ? (ed) iInterfaceQueryLocalInterface4 : new cd(strongBinder4);
                }
                m1(aVarH3, ds2Var4, string5, string6, cdVar6);
                parcel2.writeNoException();
                return true;
            case 8:
                k();
                parcel2.writeNoException();
                return true;
            case 9:
                m();
                parcel2.writeNoException();
                return true;
            case 10:
                K1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), (ds2) vc2.a(parcel, ds2.CREATOR), parcel.readString(), ui.D3(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                y3((ds2) vc2.a(parcel, ds2.CREATOR), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 12:
                n();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zL = l();
                parcel2.writeNoException();
                ClassLoader classLoader = vc2.f7895a;
                parcel2.writeInt(zL ? 1 : 0);
                return true;
            case 14:
                c.d.b.a.c.a aVarH4 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                ds2 ds2Var5 = (ds2) vc2.a(parcel, ds2.CREATOR);
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    cdVar5 = iInterfaceQueryLocalInterface5 instanceof ed ? (ed) iInterfaceQueryLocalInterface5 : new cd(strongBinder5);
                }
                S2(aVarH4, ds2Var5, string7, string8, cdVar5, (b5) vc2.a(parcel, b5.CREATOR), parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            case 15:
            case 16:
                parcel2.writeNoException();
                vc2.d(parcel2, null);
                return true;
            case 17:
                parcelableR = r();
                parcel2.writeNoException();
                vc2.c(parcel2, parcelableR);
                return true;
            case 18:
                parcelableR = o();
                parcel2.writeNoException();
                vc2.c(parcel2, parcelableR);
                return true;
            case 19:
                parcelableR = q();
                parcel2.writeNoException();
                vc2.c(parcel2, parcelableR);
                return true;
            case ModuleDescriptor.MODULE_VERSION /* 20 */:
                d2((ds2) vc2.a(parcel, ds2.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 21:
                R(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 22:
                parcel2.writeNoException();
                ClassLoader classLoader2 = vc2.f7895a;
                parcel2.writeInt(0);
                return true;
            case 23:
                R0(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), ui.D3(parcel.readStrongBinder()), parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            case 24:
                iInterfaceD = v();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceD);
                return true;
            case 25:
                ClassLoader classLoader3 = vc2.f7895a;
                k0(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 26:
                iInterfaceD = C();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceD);
                return true;
            case 27:
                iInterfaceD = a2();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceD);
                return true;
            case 28:
                c.d.b.a.c.a aVarH5 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                ds2 ds2Var6 = (ds2) vc2.a(parcel, ds2.CREATOR);
                String string9 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    cdVar4 = iInterfaceQueryLocalInterface6 instanceof ed ? (ed) iInterfaceQueryLocalInterface6 : new cd(strongBinder6);
                }
                N1(aVarH5, ds2Var6, string9, cdVar4);
                parcel2.writeNoException();
                return true;
            case 29:
            default:
                return false;
            case 30:
                k3(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 31:
                c.d.b.a.c.a aVarH6 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
                    o9Var = iInterfaceQueryLocalInterface7 instanceof p9 ? (p9) iInterfaceQueryLocalInterface7 : new o9(strongBinder7);
                }
                G0(aVarH6, o9Var, parcel.createTypedArrayList(t9.CREATOR));
                parcel2.writeNoException();
                return true;
            case 32:
                c.d.b.a.c.a aVarH7 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                ds2 ds2Var7 = (ds2) vc2.a(parcel, ds2.CREATOR);
                String string10 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    cdVar3 = iInterfaceQueryLocalInterface8 instanceof ed ? (ed) iInterfaceQueryLocalInterface8 : new cd(strongBinder8);
                }
                Y2(aVarH7, ds2Var7, string10, cdVar3);
                parcel2.writeNoException();
                return true;
            case 33:
                parcelableR = J();
                parcel2.writeNoException();
                vc2.c(parcel2, parcelableR);
                return true;
            case 34:
                parcelableR = j0();
                parcel2.writeNoException();
                vc2.c(parcel2, parcelableR);
                return true;
            case 35:
                c.d.b.a.c.a aVarH8 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                hs2 hs2Var3 = (hs2) vc2.a(parcel, hs2.CREATOR);
                ds2 ds2Var8 = (ds2) vc2.a(parcel, ds2.CREATOR);
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    cdVar2 = iInterfaceQueryLocalInterface9 instanceof ed ? (ed) iInterfaceQueryLocalInterface9 : new cd(strongBinder9);
                }
                u2(aVarH8, hs2Var3, ds2Var8, string11, string12, cdVar2);
                parcel2.writeNoException();
                return true;
            case 36:
                iInterfaceD = F();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceD);
                return true;
            case 37:
                L1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
        }
    }
}
