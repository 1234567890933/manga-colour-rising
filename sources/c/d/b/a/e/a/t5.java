package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class t5 extends uc2 implements u5 {
    public t5() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        IInterface bVar;
        String strU;
        double d2;
        String strQ;
        IInterface iInterfaceS;
        switch (i) {
            case 2:
                bVar = new c.d.b.a.c.b(((hi0) this).f5009c);
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 3:
                strU = ((hi0) this).f5010d.u();
                parcel2.writeNoException();
                parcel2.writeString(strU);
                return true;
            case 4:
                List<?> listV = ((hi0) this).f5010d.v();
                parcel2.writeNoException();
                parcel2.writeList(listV);
                return true;
            case 5:
                strU = ((hi0) this).f5010d.c();
                parcel2.writeNoException();
                parcel2.writeString(strU);
                return true;
            case 6:
                ke0 ke0Var = ((hi0) this).f5010d;
                synchronized (ke0Var) {
                    bVar = ke0Var.o;
                }
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 7:
                strU = ((hi0) this).f5010d.e();
                parcel2.writeNoException();
                parcel2.writeString(strU);
                return true;
            case 8:
                ke0 ke0Var2 = ((hi0) this).f5010d;
                synchronized (ke0Var2) {
                    d2 = ke0Var2.n;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(d2);
                return true;
            case 9:
                ke0 ke0Var3 = ((hi0) this).f5010d;
                synchronized (ke0Var3) {
                    strQ = ke0Var3.q("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 10:
                ke0 ke0Var4 = ((hi0) this).f5010d;
                synchronized (ke0Var4) {
                    strQ = ke0Var4.q("price");
                }
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 11:
                Bundle bundleD = ((hi0) this).f5010d.d();
                parcel2.writeNoException();
                vc2.c(parcel2, bundleD);
                return true;
            case 12:
                ((hi0) this).f5009c.b();
                parcel2.writeNoException();
                return true;
            case 13:
                iInterfaceS = ((hi0) this).f5010d.s();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceS);
                return true;
            case 14:
                ((hi0) this).f5009c.g((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zH = ((hi0) this).f5009c.h((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zH ? 1 : 0);
                return true;
            case 16:
                ((hi0) this).f5009c.i((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 17:
                iInterfaceS = ((hi0) this).f5010d.t();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceS);
                return true;
            case 18:
                iInterfaceS = ((hi0) this).f5010d.g();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceS);
                return true;
            case 19:
                strU = ((hi0) this).f5008b;
                parcel2.writeNoException();
                parcel2.writeString(strU);
                return true;
            default:
                return false;
        }
    }
}
