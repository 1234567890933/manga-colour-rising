package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class fl extends uc2 implements gl {
    public fl() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ((ah) this).K(parcel.readString(), parcel.readString());
        } else if (i == 2) {
            ((ah) this).f3483b.a(parcel.readString());
        } else {
            if (i != 3) {
                return false;
            }
            ((ah) this).S(parcel.readString(), parcel.readString(), (Bundle) vc2.a(parcel, Bundle.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
