package c.d.b.a.b.i;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends c.d.b.a.e.c.a implements k0 {
    public j0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // c.d.b.a.b.i.k0
    public final int c() {
        Parcel parcelX = X(2, h0());
        int i = parcelX.readInt();
        parcelX.recycle();
        return i;
    }

    @Override // c.d.b.a.b.i.k0
    public final c.d.b.a.c.a e() {
        return c.a.a.a.a.n(X(1, h0()));
    }
}
