package c.d.b.a.e.a;

import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fg implements qm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qm f4545a = new fg();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.qm
    public final Object a(Object obj) {
        int i = hl1.f5031b;
        if (obj == 0) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.omid.IOmid");
        return iInterfaceQueryLocalInterface instanceof il1 ? (il1) iInterfaceQueryLocalInterface : new gl1(obj);
    }
}
