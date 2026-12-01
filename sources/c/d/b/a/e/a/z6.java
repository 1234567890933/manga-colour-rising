package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class z6 extends uc2 implements a7 {
    public z6() {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String strC;
        List listD;
        IInterface iInterfaceF;
        String strQ;
        int i3;
        boolean z;
        w6 v6Var = null;
        j0 i0Var = null;
        switch (i) {
            case 2:
                strC = ((oi0) this).c();
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 3:
                listD = ((oi0) this).d();
                parcel2.writeNoException();
                parcel2.writeList(listD);
                return true;
            case 4:
                strC = ((oi0) this).g();
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 5:
                iInterfaceF = ((oi0) this).f();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceF);
                return true;
            case 6:
                strC = ((oi0) this).i();
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 7:
                ke0 ke0Var = ((oi0) this).f6488d;
                synchronized (ke0Var) {
                    strQ = ke0Var.q("advertiser");
                }
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 8:
                double dJ = ((oi0) this).j();
                parcel2.writeNoException();
                parcel2.writeDouble(dJ);
                return true;
            case 9:
                ke0 ke0Var2 = ((oi0) this).f6488d;
                synchronized (ke0Var2) {
                    strQ = ke0Var2.q("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 10:
                ke0 ke0Var3 = ((oi0) this).f6488d;
                synchronized (ke0Var3) {
                    strQ = ke0Var3.q("price");
                }
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 11:
                iInterfaceF = ((oi0) this).p();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceF);
                return true;
            case 12:
                strC = ((oi0) this).f6486b;
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 13:
                ((oi0) this).f6487c.b();
                parcel2.writeNoException();
                return true;
            case 14:
                iInterfaceF = ((oi0) this).l();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceF);
                return true;
            case 15:
                ((oi0) this).f6487c.g((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 16:
                boolean zH = ((oi0) this).f6487c.h((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                i3 = zH;
                parcel2.writeInt(i3);
                return true;
            case 17:
                ((oi0) this).f6487c.i((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 18:
                c.d.b.a.c.b bVar = new c.d.b.a.c.b(((oi0) this).f6487c);
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 19:
                iInterfaceF = ((oi0) this).f6488d.g();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceF);
                return true;
            case ModuleDescriptor.MODULE_VERSION /* 20 */:
                Bundle bundleD = ((oi0) this).f6488d.d();
                parcel2.writeNoException();
                vc2.c(parcel2, bundleD);
                return true;
            case 21:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    v6Var = iInterfaceQueryLocalInterface instanceof w6 ? (w6) iInterfaceQueryLocalInterface : new v6(strongBinder);
                }
                ((oi0) this).J3(v6Var);
                parcel2.writeNoException();
                return true;
            case 22:
                fe0 fe0Var = ((oi0) this).f6487c;
                synchronized (fe0Var) {
                    fe0Var.k.n();
                }
                parcel2.writeNoException();
                return true;
            case 23:
                listD = ((oi0) this).v();
                parcel2.writeNoException();
                parcel2.writeList(listD);
                return true;
            case 24:
                boolean zQ = ((oi0) this).Q();
                parcel2.writeNoException();
                z = zQ;
                ClassLoader classLoader = vc2.f7895a;
                i3 = z;
                parcel2.writeInt(i3);
                return true;
            case 25:
                ((oi0) this).D3(m1.D3(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 26:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdListener");
                    i0Var = iInterfaceQueryLocalInterface2 instanceof j0 ? (j0) iInterfaceQueryLocalInterface2 : new i0(strongBinder2);
                }
                ((oi0) this).E3(i0Var);
                parcel2.writeNoException();
                return true;
            case 27:
                ((oi0) this).F3();
                parcel2.writeNoException();
                return true;
            case 28:
                ((oi0) this).G3();
                parcel2.writeNoException();
                return true;
            case 29:
                iInterfaceF = ((oi0) this).x();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceF);
                return true;
            case 30:
                boolean zH3 = ((oi0) this).H3();
                parcel2.writeNoException();
                z = zH3;
                ClassLoader classLoader2 = vc2.f7895a;
                i3 = z;
                parcel2.writeInt(i3);
                return true;
            case 31:
                k40 k40Var = ((Boolean) ct2.j.f.a(w2.i4)).booleanValue() ? ((oi0) this).f6487c.f : null;
                parcel2.writeNoException();
                vc2.d(parcel2, k40Var);
                return true;
            case 32:
                ((oi0) this).I3(u0.D3(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
