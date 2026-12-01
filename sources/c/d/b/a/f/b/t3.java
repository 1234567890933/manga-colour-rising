package c.d.b.a.f.b;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class t3 extends c.d.b.a.b.i.b<k3> {
    public t3(Context context, Looper looper, c.d.b.a.b.i.b.a aVar, c.d.b.a.b.i.b.InterfaceC0081b interfaceC0081b) {
        super(context, looper, 93, aVar, interfaceC0081b, null);
    }

    @Override // c.d.b.a.b.i.b
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof k3 ? (k3) iInterfaceQueryLocalInterface : new m3(iBinder);
    }

    @Override // c.d.b.a.b.i.b
    public final int e() {
        return 12451000;
    }

    @Override // c.d.b.a.b.i.b
    public final String g() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // c.d.b.a.b.i.b
    public final String h() {
        return "com.google.android.gms.measurement.START";
    }
}
