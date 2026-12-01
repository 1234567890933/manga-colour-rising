package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class us2 extends bt2<bg> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xc f7783c;

    public us2(Context context, xc xcVar) {
        this.f7782b = context;
        this.f7783c = xcVar;
    }

    @Override // c.d.b.a.e.a.bt2
    public final /* bridge */ /* synthetic */ bg a() {
        return null;
    }

    @Override // c.d.b.a.e.a.bt2
    public final bg b() {
        try {
            return ((eg) b.v.c.n0(this.f7782b, "com.google.android.gms.ads.DynamiteOfflineUtilsCreatorImpl", ts2.f7566a)).d0(new c.d.b.a.c.b(this.f7782b), this.f7783c, 210402000);
        } catch (RemoteException | rm | NullPointerException unused) {
            return null;
        }
    }

    @Override // c.d.b.a.e.a.bt2
    public final bg c(b0 b0Var) {
        return b0Var.g2(new c.d.b.a.c.b(this.f7782b), this.f7783c, 210402000);
    }
}
