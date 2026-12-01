package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class fd extends tc2 implements gd {
    public fd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
    }

    @Override // c.d.b.a.e.a.gd
    public final c.d.b.a.c.a c() {
        return c.a.a.a.a.n(h0(1, X()));
    }

    @Override // c.d.b.a.e.a.gd
    public final boolean d() {
        Parcel parcelH0 = h0(2, X());
        ClassLoader classLoader = vc2.f7895a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }
}
