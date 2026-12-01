package c.d.b.a.e.a;

import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rs2 implements qm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qm f7160a = new rs2();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.qm
    public final Object a(Object obj) {
        int i = nl.f6298b;
        if (obj == 0) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
        return iInterfaceQueryLocalInterface instanceof ol ? (ol) iInterfaceQueryLocalInterface : new ml(obj);
    }
}
