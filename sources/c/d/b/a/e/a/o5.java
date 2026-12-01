package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class o5 extends uc2 implements p5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f6412b = 0;

    public o5() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        j5 h5Var;
        switch (i) {
            case 1:
                w2(parcel.readString(), c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 2:
                c.d.b.a.c.a aVarW = w(parcel.readString());
                parcel2.writeNoException();
                vc2.d(parcel2, aVarW);
                return true;
            case 3:
                c2(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 4:
                c();
                break;
            case 5:
                c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                parcel.readInt();
                break;
            case 6:
                M(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 7:
                A3(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    h5Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    h5Var = iInterfaceQueryLocalInterface instanceof j5 ? (j5) iInterfaceQueryLocalInterface : new h5(strongBinder);
                }
                l3(h5Var);
                break;
            case 9:
                Q2(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
