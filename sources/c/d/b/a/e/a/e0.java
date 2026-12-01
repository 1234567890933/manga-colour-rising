package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class e0 extends uc2 implements f0 {
    public e0() {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            xr2 xr2Var = (xr2) vc2.a(parcel, xr2.CREATOR);
            c.d.b.a.a.k kVar = ((b) this).f3614b;
            if (kVar != null) {
                kVar.b(xr2Var.t());
            }
        } else if (i == 2) {
            c.d.b.a.a.k kVar2 = ((b) this).f3614b;
            if (kVar2 != null) {
                kVar2.c();
            }
        } else if (i == 3) {
            c.d.b.a.a.k kVar3 = ((b) this).f3614b;
            if (kVar3 != null) {
                kVar3.a();
            }
        } else {
            if (i != 4) {
                return false;
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
