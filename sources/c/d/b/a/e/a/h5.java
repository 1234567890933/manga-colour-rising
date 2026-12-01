package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class h5 extends tc2 implements j5 {
    public h5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // c.d.b.a.e.a.j5
    public final c.d.b.a.c.a g() {
        return c.a.a.a.a.n(h0(4, X()));
    }

    @Override // c.d.b.a.e.a.j5
    public final a1 h() {
        Parcel parcelH0 = h0(7, X());
        a1 a1VarD3 = z0.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return a1VarD3;
    }
}
