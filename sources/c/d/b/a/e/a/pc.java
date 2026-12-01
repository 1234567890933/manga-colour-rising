package c.d.b.a.e.a;

import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pc implements qm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qm f6647a = new pc();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.qm
    public final Object a(Object obj) {
        int i = at.f3574b;
        if (obj == 0) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.measurement.IMeasurementManager");
        return iInterfaceQueryLocalInterface instanceof bt ? (bt) iInterfaceQueryLocalInterface : new zs(obj);
    }
}
