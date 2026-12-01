package c.d.b.a.e.a;

import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ts2 implements qm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qm f7566a = new ts2();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.qm
    public final Object a(Object obj) {
        int i = dg.f4099b;
        if (obj == 0) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
        return iInterfaceQueryLocalInterface instanceof eg ? (eg) iInterfaceQueryLocalInterface : new cg(obj);
    }
}
