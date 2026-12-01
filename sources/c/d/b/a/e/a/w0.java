package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends tc2 implements x0 {
    public w0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo");
    }

    @Override // c.d.b.a.e.a.x0
    public final String c() {
        Parcel parcelH0 = h0(1, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.x0
    public final String d() {
        Parcel parcelH0 = h0(2, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.x0
    public final List<ms2> g() {
        Parcel parcelH0 = h0(3, X());
        ArrayList arrayListCreateTypedArrayList = parcelH0.createTypedArrayList(ms2.CREATOR);
        parcelH0.recycle();
        return arrayListCreateTypedArrayList;
    }
}
