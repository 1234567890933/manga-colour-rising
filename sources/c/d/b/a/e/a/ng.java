package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class ng extends uc2 implements og {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f6257b = 0;

    public ng() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                a3((Bundle) vc2.a(parcel, Bundle.CREATOR));
                break;
            case 2:
                break;
            case 3:
                h();
                break;
            case 4:
                j();
                break;
            case 5:
                k();
                break;
            case 6:
                Bundle bundle = (Bundle) vc2.a(parcel, Bundle.CREATOR);
                S1(bundle);
                parcel2.writeNoException();
                vc2.c(parcel2, bundle);
                return true;
            case 7:
                n();
                break;
            case 8:
                l();
                break;
            case 9:
                r();
                break;
            case 10:
                c();
                break;
            case 11:
                boolean zG = g();
                parcel2.writeNoException();
                ClassLoader classLoader = vc2.f7895a;
                parcel2.writeInt(zG ? 1 : 0);
                return true;
            case 12:
                parcel.readInt();
                parcel.readInt();
                break;
            case 13:
                H(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 14:
                d();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
