package c.d.b.a.e.a;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xg extends tc2 implements zg {
    public xg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
    }

    @Override // c.d.b.a.e.a.zg
    public final void E(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.a.zg
    public final void I2(List<Uri> list) {
        Parcel parcelX = X();
        parcelX.writeTypedList(list);
        J1(1, parcelX);
    }
}
