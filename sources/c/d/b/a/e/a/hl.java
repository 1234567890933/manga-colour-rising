package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class hl extends tc2 implements ll {
    public hl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // c.d.b.a.e.a.ll
    public final void O1(c.d.b.a.c.a aVar, pl plVar, gl glVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, plVar);
        vc2.d(parcelX, glVar);
        J1(1, parcelX);
    }
}
