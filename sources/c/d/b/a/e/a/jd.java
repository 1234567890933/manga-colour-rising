package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class jd extends tc2 implements IInterface {
    public jd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
    }

    public final Bundle P1() {
        Parcel parcelH0 = h0(13, X());
        Bundle bundle = (Bundle) vc2.a(parcelH0, Bundle.CREATOR);
        parcelH0.recycle();
        return bundle;
    }

    public final a1 T1() {
        Parcel parcelH0 = h0(16, X());
        a1 a1VarD3 = z0.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return a1VarD3;
    }

    public final l5 f() {
        Parcel parcelH0 = h0(5, X());
        l5 l5VarD3 = y4.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return l5VarD3;
    }

    public final f5 p2() {
        Parcel parcelH0 = h0(19, X());
        f5 f5VarD3 = e5.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return f5VarD3;
    }

    public final c.d.b.a.c.a q() {
        return c.a.a.a.a.n(h0(20, X()));
    }

    public final c.d.b.a.c.a y() {
        return c.a.a.a.a.n(h0(21, X()));
    }

    public final c.d.b.a.c.a z() {
        return c.a.a.a.a.n(h0(15, X()));
    }
}
