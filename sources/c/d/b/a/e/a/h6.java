package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class h6 extends uc2 implements i6 {
    public h6() {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        z5 x5Var;
        if (i != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            x5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
            x5Var = iInterfaceQueryLocalInterface instanceof z5 ? (z5) iInterfaceQueryLocalInterface : new x5(strongBinder);
        }
        ((e7) this).v0(x5Var, parcel.readString());
        parcel2.writeNoException();
        return true;
    }
}
