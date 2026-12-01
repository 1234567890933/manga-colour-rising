package c.d.b.a.e.a;

import android.os.Parcel;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public abstract class we extends uc2 implements xe {
    public we() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            String string = parcel.readString();
            n11 n11Var = (n11) this;
            synchronized (n11Var) {
                if (!n11Var.f) {
                    if (string == null) {
                        n11Var.E("Adapter returned null signals");
                    } else {
                        try {
                            n11Var.f6177e.put("signals", string);
                        } catch (JSONException unused) {
                        }
                        n11Var.f6176d.a(n11Var.f6177e);
                        n11Var.f = true;
                    }
                }
            }
        } else if (i == 2) {
            ((n11) this).E(parcel.readString());
        } else {
            if (i != 3) {
                return false;
            }
            xr2 xr2Var = (xr2) vc2.a(parcel, xr2.CREATOR);
            n11 n11Var2 = (n11) this;
            synchronized (n11Var2) {
                if (!n11Var2.f) {
                    try {
                        n11Var2.f6177e.put("signal_error", xr2Var.f8423c);
                    } catch (JSONException unused2) {
                    }
                    n11Var2.f6176d.a(n11Var2.f6177e);
                    n11Var2.f = true;
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
