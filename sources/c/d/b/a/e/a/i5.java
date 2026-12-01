package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i5 extends uc2 implements j5 {
    public i5() {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        float f;
        IInterface iInterfaceG;
        m6 m6Var;
        int i3 = 0;
        float fM = 0.0f;
        switch (i) {
            case 2:
                wd0 wd0Var = (wd0) this;
                if (((Boolean) ct2.j.f.a(w2.L3)).booleanValue()) {
                    ke0 ke0Var = wd0Var.f8129b;
                    synchronized (ke0Var) {
                        f = ke0Var.t;
                    }
                    if (f != 0.0f) {
                        ke0 ke0Var2 = wd0Var.f8129b;
                        synchronized (ke0Var2) {
                            fM = ke0Var2.t;
                        }
                    } else if (wd0Var.f8129b.s() != null) {
                        try {
                            fM = wd0Var.f8129b.s().m();
                        } catch (RemoteException e2) {
                            b.v.c.p1("Remote exception getting video controller aspect ratio.", e2);
                        }
                        break;
                    } else {
                        c.d.b.a.c.a aVar = wd0Var.f8130c;
                        if (aVar != null) {
                            fM = wd0.D3(aVar);
                        } else {
                            l5 l5VarW = wd0Var.f8129b.w();
                            if (l5VarW != null) {
                                float fC = (l5VarW.c() == -1 || l5VarW.d() == -1) ? 0.0f : l5VarW.c() / l5VarW.d();
                                fM = fC == 0.0f ? wd0.D3(l5VarW.a()) : fC;
                            }
                        }
                    }
                }
                parcel2.writeNoException();
                parcel2.writeFloat(fM);
                return true;
            case 3:
                ((wd0) this).f8130c = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                parcel2.writeNoException();
                return true;
            case 4:
                iInterfaceG = ((wd0) this).g();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceG);
                return true;
            case 5:
                wd0 wd0Var2 = (wd0) this;
                if (((Boolean) ct2.j.f.a(w2.M3)).booleanValue() && wd0Var2.f8129b.s() != null) {
                    fM = wd0Var2.f8129b.s().h();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(fM);
                return true;
            case 6:
                wd0 wd0Var3 = (wd0) this;
                if (((Boolean) ct2.j.f.a(w2.M3)).booleanValue() && wd0Var3.f8129b.s() != null) {
                    fM = wd0Var3.f8129b.s().j();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(fM);
                return true;
            case 7:
                iInterfaceG = ((wd0) this).h();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceG);
                return true;
            case 8:
                wd0 wd0Var4 = (wd0) this;
                if (((Boolean) ct2.j.f.a(w2.M3)).booleanValue() && wd0Var4.f8129b.s() != null) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 9:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    m6Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    m6Var = iInterfaceQueryLocalInterface instanceof m6 ? (m6) iInterfaceQueryLocalInterface : new m6(strongBinder);
                }
                wd0 wd0Var5 = (wd0) this;
                if (((Boolean) ct2.j.f.a(w2.M3)).booleanValue() && (wd0Var5.f8129b.s() instanceof es)) {
                    es esVar = (es) wd0Var5.f8129b.s();
                    synchronized (esVar.f4401c) {
                        esVar.o = m6Var;
                        break;
                    }
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
