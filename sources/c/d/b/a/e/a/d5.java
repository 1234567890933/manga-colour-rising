package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d5 extends tc2 implements f5 {
    public d5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    @Override // c.d.b.a.e.a.f5
    public final String a() {
        Parcel parcelH0 = h0(2, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.f5
    public final List<l5> b() {
        Parcel parcelH0 = h0(3, X());
        ArrayList arrayList = parcelH0.readArrayList(vc2.f7895a);
        parcelH0.recycle();
        return arrayList;
    }
}
