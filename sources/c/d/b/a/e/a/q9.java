package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q9 extends tc2 implements s9 {
    public q9(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.initialization.IInitializationCallback");
    }

    @Override // c.d.b.a.e.a.s9
    public final void R1(List<m9> list) {
        Parcel parcelX = X();
        parcelX.writeTypedList(list);
        J1(1, parcelX);
    }
}
