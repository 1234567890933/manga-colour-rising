package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class v5 extends uc2 implements w5 {
    public v5() {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        IInterface bVar;
        String strU;
        String strQ;
        IInterface iInterfaceS;
        switch (i) {
            case 2:
                bVar = new c.d.b.a.c.b(((ji0) this).f5413c);
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 3:
                strU = ((ji0) this).f5414d.u();
                parcel2.writeNoException();
                parcel2.writeString(strU);
                return true;
            case 4:
                List<?> listV = ((ji0) this).f5414d.v();
                parcel2.writeNoException();
                parcel2.writeList(listV);
                return true;
            case 5:
                strU = ((ji0) this).f5414d.c();
                parcel2.writeNoException();
                parcel2.writeString(strU);
                return true;
            case 6:
                ke0 ke0Var = ((ji0) this).f5414d;
                synchronized (ke0Var) {
                    bVar = ke0Var.p;
                }
                parcel2.writeNoException();
                vc2.d(parcel2, bVar);
                return true;
            case 7:
                strU = ((ji0) this).f5414d.e();
                parcel2.writeNoException();
                parcel2.writeString(strU);
                return true;
            case 8:
                ke0 ke0Var2 = ((ji0) this).f5414d;
                synchronized (ke0Var2) {
                    strQ = ke0Var2.q("advertiser");
                }
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 9:
                Bundle bundleD = ((ji0) this).f5414d.d();
                parcel2.writeNoException();
                vc2.c(parcel2, bundleD);
                return true;
            case 10:
                ((ji0) this).f5413c.b();
                parcel2.writeNoException();
                return true;
            case 11:
                iInterfaceS = ((ji0) this).f5414d.s();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceS);
                return true;
            case 12:
                ((ji0) this).f5413c.g((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zH = ((ji0) this).f5413c.h((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zH ? 1 : 0);
                return true;
            case 14:
                ((ji0) this).f5413c.i((Bundle) vc2.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 15:
                iInterfaceS = ((ji0) this).f5414d.t();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceS);
                return true;
            case 16:
                iInterfaceS = ((ji0) this).f5414d.g();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceS);
                return true;
            case 17:
                strU = ((ji0) this).f5412b;
                parcel2.writeNoException();
                parcel2.writeString(strU);
                return true;
            default:
                return false;
        }
    }
}
