package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class x9 extends uc2 implements y9 {
    public x9() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        he0 he0Var;
        IInterface iInterfaceA = null;
        iInterfaceA = null;
        iInterfaceA = null;
        iInterfaceA = null;
        aa z9Var = null;
        if (i != 3) {
            if (i == 4) {
                ((fi0) this).b();
            } else if (i == 5) {
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                    z9Var = iInterfaceQueryLocalInterface instanceof aa ? (aa) iInterfaceQueryLocalInterface : new z9(strongBinder);
                }
                ((fi0) this).D3(aVarH0, z9Var);
            } else if (i == 6) {
                c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                b.v.c.e("#008 Must be called on the main UI thread.");
                ((fi0) this).D3(aVarH1, new ei0());
            } else {
                if (i != 7) {
                    return false;
                }
                fi0 fi0Var = (fi0) this;
                b.v.c.e("#008 Must be called on the main UI thread.");
                if (fi0Var.f4563e) {
                    b.v.c.n1("getVideoController: Instream ad should not be used after destroyed");
                } else {
                    fe0 fe0Var = fi0Var.f4562d;
                    if (fe0Var != null && (he0Var = fe0Var.A) != null) {
                        iInterfaceA = he0Var.a();
                    }
                }
            }
            parcel2.writeNoException();
            return true;
        }
        fi0 fi0Var2 = (fi0) this;
        b.v.c.e("#008 Must be called on the main UI thread.");
        if (fi0Var2.f4563e) {
            b.v.c.n1("getVideoController: Instream ad should not be used after destroyed");
        } else {
            iInterfaceA = fi0Var2.f4561c;
        }
        parcel2.writeNoException();
        vc2.d(parcel2, iInterfaceA);
        return true;
    }
}
