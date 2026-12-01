package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class je extends uc2 implements ke {
    public je() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            ((ex0) ((rx0) this).f7173b.f5731c).h();
        } else if (i == 3) {
            ((ex0) ((rx0) this).f7173b.f5731c).u3(0, parcel.readString());
        } else {
            if (i != 4) {
                return false;
            }
            ((ex0) ((rx0) this).f7173b.f5731c).K0((xr2) vc2.a(parcel, xr2.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
