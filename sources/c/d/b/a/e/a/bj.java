package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class bj extends uc2 implements IInterface {
    public bj() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        k40 k40Var;
        r0 q0Var;
        AtomicReference<ln1> atomicReference;
        Bundle bundle;
        mj0 mj0Var;
        int i3 = 0;
        i3 = 0;
        hj fjVar = null;
        hj fjVar2 = null;
        iInterface = null;
        iInterface = null;
        IInterface iInterface = null;
        mf1 mf1Var = null;
        ij ijVar = null;
        str = null;
        String str = null;
        ej cjVar = null;
        switch (i) {
            case 1:
                ds2 ds2Var = (ds2) vc2.a(parcel, ds2.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    fjVar = iInterfaceQueryLocalInterface instanceof hj ? (hj) iInterfaceQueryLocalInterface : new fj(strongBinder);
                }
                ((of1) this).D3(ds2Var, fjVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    cjVar = iInterfaceQueryLocalInterface2 instanceof ej ? (ej) iInterfaceQueryLocalInterface2 : new cj(strongBinder2);
                }
                b.v.c.e("#008 Must be called on the main UI thread.");
                ((of1) this).f6468c.f3699e.set(cjVar);
                parcel2.writeNoException();
                return true;
            case 3:
                b.v.c.e("#008 Must be called on the main UI thread.");
                mj0 mj0Var2 = ((of1) this).g;
                if (mj0Var2 != null && !mj0Var2.r) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 4:
                of1 of1Var = (of1) this;
                synchronized (of1Var) {
                    mj0 mj0Var3 = of1Var.g;
                    if (mj0Var3 != null && (k40Var = mj0Var3.f) != null) {
                        str = k40Var.f5547b;
                    }
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 5:
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                of1 of1Var2 = (of1) this;
                synchronized (of1Var2) {
                    of1Var2.F3(aVarH0, of1Var2.h);
                }
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    ijVar = iInterfaceQueryLocalInterface3 instanceof ij ? (ij) iInterfaceQueryLocalInterface3 : new ij(strongBinder3);
                }
                b.v.c.e("#008 Must be called on the main UI thread.");
                ((of1) this).f6468c.g.set(ijVar);
                parcel2.writeNoException();
                return true;
            case 7:
                kj kjVar = (kj) vc2.a(parcel, kj.CREATOR);
                of1 of1Var3 = (of1) this;
                synchronized (of1Var3) {
                    b.v.c.e("#008 Must be called on the main UI thread.");
                    ig1 ig1Var = of1Var3.f6470e;
                    ig1Var.f5183a = kjVar.f5655b;
                    ig1Var.f5184b = kjVar.f5656c;
                }
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    q0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
                    q0Var = iInterfaceQueryLocalInterface4 instanceof r0 ? (r0) iInterfaceQueryLocalInterface4 : new q0(strongBinder4);
                }
                of1 of1Var4 = (of1) this;
                if (q0Var == null) {
                    atomicReference = of1Var4.f6468c.f3697c;
                } else {
                    bf1 bf1Var = of1Var4.f6468c;
                    mf1Var = new mf1(of1Var4, q0Var);
                    atomicReference = bf1Var.f3697c;
                }
                atomicReference.set(mf1Var);
                parcel2.writeNoException();
                return true;
            case 9:
                b.v.c.e("#008 Must be called on the main UI thread.");
                mj0 mj0Var4 = ((of1) this).g;
                if (mj0Var4 != null) {
                    k60 k60Var = mj0Var4.n;
                    synchronized (k60Var) {
                        bundle = new Bundle(k60Var.f5564c);
                    }
                } else {
                    bundle = new Bundle();
                }
                parcel2.writeNoException();
                vc2.c(parcel2, bundle);
                return true;
            case 10:
                c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                ClassLoader classLoader2 = vc2.f7895a;
                ((of1) this).F3(aVarH1, parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 11:
                b.v.c.e("#008 Must be called on the main UI thread.");
                mj0 mj0Var5 = ((of1) this).g;
                if (mj0Var5 != null) {
                    iInterface = mj0Var5.p;
                }
                parcel2.writeNoException();
                vc2.d(parcel2, iInterface);
                return true;
            case 12:
                of1 of1Var5 = (of1) this;
                if (((Boolean) ct2.j.f.a(w2.i4)).booleanValue() && (mj0Var = of1Var5.g) != null) {
                    iInterface = mj0Var.f;
                }
                parcel2.writeNoException();
                vc2.d(parcel2, iInterface);
                return true;
            case 13:
                v0 v0VarD3 = u0.D3(parcel.readStrongBinder());
                b.v.c.e("setOnPaidEventListener must be called on the main UI thread.");
                ((of1) this).f6468c.i.set(v0VarD3);
                parcel2.writeNoException();
                return true;
            case 14:
                ds2 ds2Var2 = (ds2) vc2.a(parcel, ds2.CREATOR);
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    fjVar2 = iInterfaceQueryLocalInterface5 instanceof hj ? (hj) iInterfaceQueryLocalInterface5 : new fj(strongBinder5);
                }
                ((of1) this).E3(ds2Var2, fjVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                ClassLoader classLoader3 = vc2.f7895a;
                ((of1) this).G3(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
