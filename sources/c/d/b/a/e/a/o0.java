package c.d.b.a.e.a;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 extends uc2 implements p0 {
    public o0() {
        super("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        W((xr2) vc2.a(parcel, xr2.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
