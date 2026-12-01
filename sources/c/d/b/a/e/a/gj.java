package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class gj extends uc2 implements hj {
    public gj() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ((fo0) this).c();
        } else if (i == 2) {
            int i3 = parcel.readInt();
            ho0 ho0Var = ((fo0) this).f4609b;
            ho0Var.f5046b.c(ho0Var.f5045a, i3);
        } else {
            if (i != 3) {
                return false;
            }
            xr2 xr2Var = (xr2) vc2.a(parcel, xr2.CREATOR);
            ho0 ho0Var2 = ((fo0) this).f4609b;
            ho0Var2.f5046b.c(ho0Var2.f5045a, xr2Var.f8422b);
        }
        parcel2.writeNoException();
        return true;
    }
}
