package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class kc extends s0 implements hc {
    public kc() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // c.d.b.a.e.d.s0
    public final boolean X(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        ((ec) this).I((Bundle) v.a(parcel, Bundle.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
