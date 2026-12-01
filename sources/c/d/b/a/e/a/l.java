package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends uc2 implements m {
    public l() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String strD;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    boolean zG = g();
                    parcel2.writeNoException();
                    ClassLoader classLoader = vc2.f7895a;
                    parcel2.writeInt(zG ? 1 : 0);
                } else if (i == 4) {
                    strD = f();
                } else {
                    if (i != 5) {
                        return false;
                    }
                    d1((ds2) vc2.a(parcel, ds2.CREATOR), parcel.readInt());
                }
                return true;
            }
            strD = d();
            parcel2.writeNoException();
            parcel2.writeString(strD);
            return true;
        }
        T((ds2) vc2.a(parcel, ds2.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
