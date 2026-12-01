package c.d.b.a.e.a;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class k5 extends tc2 implements l5 {
    public k5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // c.d.b.a.e.a.l5
    public final c.d.b.a.c.a a() {
        return c.a.a.a.a.n(h0(1, X()));
    }

    @Override // c.d.b.a.e.a.l5
    public final Uri b() {
        Parcel parcelH0 = h0(2, X());
        Uri uri = (Uri) vc2.a(parcelH0, Uri.CREATOR);
        parcelH0.recycle();
        return uri;
    }

    @Override // c.d.b.a.e.a.l5
    public final int c() {
        Parcel parcelH0 = h0(4, X());
        int i = parcelH0.readInt();
        parcelH0.recycle();
        return i;
    }

    @Override // c.d.b.a.e.a.l5
    public final int d() {
        Parcel parcelH0 = h0(5, X());
        int i = parcelH0.readInt();
        parcelH0.recycle();
        return i;
    }

    @Override // c.d.b.a.e.a.l5
    public final double e() {
        Parcel parcelH0 = h0(3, X());
        double d2 = parcelH0.readDouble();
        parcelH0.recycle();
        return d2;
    }
}
