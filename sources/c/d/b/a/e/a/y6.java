package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y6 extends tc2 implements a7 {
    public y6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // c.d.b.a.e.a.a7
    public final String c() {
        Parcel parcelH0 = h0(2, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.a7
    public final List d() {
        Parcel parcelH0 = h0(3, X());
        ArrayList arrayList = parcelH0.readArrayList(vc2.f7895a);
        parcelH0.recycle();
        return arrayList;
    }

    @Override // c.d.b.a.e.a.a7
    public final l5 f() {
        l5 k5Var;
        Parcel parcelH0 = h0(5, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            k5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            k5Var = iInterfaceQueryLocalInterface instanceof l5 ? (l5) iInterfaceQueryLocalInterface : new k5(strongBinder);
        }
        parcelH0.recycle();
        return k5Var;
    }

    @Override // c.d.b.a.e.a.a7
    public final String g() {
        Parcel parcelH0 = h0(4, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.a7
    public final String h() {
        Parcel parcelH0 = h0(7, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.a7
    public final String i() {
        Parcel parcelH0 = h0(6, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.a7
    public final double j() {
        Parcel parcelH0 = h0(8, X());
        double d2 = parcelH0.readDouble();
        parcelH0.recycle();
        return d2;
    }

    @Override // c.d.b.a.e.a.a7
    public final String k() {
        Parcel parcelH0 = h0(9, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.a7
    public final f5 l() {
        f5 d5Var;
        Parcel parcelH0 = h0(14, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            d5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            d5Var = iInterfaceQueryLocalInterface instanceof f5 ? (f5) iInterfaceQueryLocalInterface : new d5(strongBinder);
        }
        parcelH0.recycle();
        return d5Var;
    }

    @Override // c.d.b.a.e.a.a7
    public final String m() {
        Parcel parcelH0 = h0(10, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.a7
    public final void n() {
        J1(13, X());
    }

    @Override // c.d.b.a.e.a.a7
    public final a1 p() {
        Parcel parcelH0 = h0(11, X());
        a1 a1VarD3 = z0.D3(parcelH0.readStrongBinder());
        parcelH0.recycle();
        return a1VarD3;
    }

    @Override // c.d.b.a.e.a.a7
    public final c.d.b.a.c.a q() {
        return c.a.a.a.a.n(h0(18, X()));
    }

    @Override // c.d.b.a.e.a.a7
    public final List v() {
        Parcel parcelH0 = h0(23, X());
        ArrayList arrayList = parcelH0.readArrayList(vc2.f7895a);
        parcelH0.recycle();
        return arrayList;
    }

    @Override // c.d.b.a.e.a.a7
    public final j5 x() {
        j5 h5Var;
        Parcel parcelH0 = h0(29, X());
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            h5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
            h5Var = iInterfaceQueryLocalInterface instanceof j5 ? (j5) iInterfaceQueryLocalInterface : new h5(strongBinder);
        }
        parcelH0.recycle();
        return h5Var;
    }

    @Override // c.d.b.a.e.a.a7
    public final c.d.b.a.c.a y() {
        return c.a.a.a.a.n(h0(19, X()));
    }
}
