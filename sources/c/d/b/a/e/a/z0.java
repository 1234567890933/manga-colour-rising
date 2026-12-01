package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class z0 extends uc2 implements a1 {
    public z0() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    public static a1 D3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        return iInterfaceQueryLocalInterface instanceof a1 ? (a1) iInterfaceQueryLocalInterface : new y0(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        float fH;
        d1 b1Var;
        boolean zF;
        int i3;
        switch (i) {
            case 1:
                c();
                parcel2.writeNoException();
                return true;
            case 2:
                d();
                parcel2.writeNoException();
                return true;
            case 3:
                ClassLoader classLoader = vc2.f7895a;
                N(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 4:
                zF = f();
                parcel2.writeNoException();
                i3 = zF;
                ClassLoader classLoader2 = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 5:
                int i4 = i();
                parcel2.writeNoException();
                parcel2.writeInt(i4);
                return true;
            case 6:
                fH = h();
                parcel2.writeNoException();
                parcel2.writeFloat(fH);
                return true;
            case 7:
                fH = j();
                parcel2.writeNoException();
                parcel2.writeFloat(fH);
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    b1Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
                    b1Var = iInterfaceQueryLocalInterface instanceof d1 ? (d1) iInterfaceQueryLocalInterface : new b1(strongBinder);
                }
                b2(b1Var);
                parcel2.writeNoException();
                return true;
            case 9:
                fH = m();
                parcel2.writeNoException();
                parcel2.writeFloat(fH);
                return true;
            case 10:
                zF = p();
                parcel2.writeNoException();
                i3 = zF;
                ClassLoader classLoader3 = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 11:
                d1 d1VarU = u();
                parcel2.writeNoException();
                vc2.d(parcel2, d1VarU);
                return true;
            case 12:
                boolean zN = n();
                parcel2.writeNoException();
                i3 = zN;
                ClassLoader classLoader4 = vc2.f7895a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                l();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
