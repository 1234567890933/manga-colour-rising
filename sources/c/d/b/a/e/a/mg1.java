package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class mg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2 f6042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v9 f6043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m21 f6044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ds2 f6045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hs2 f6046e;
    public final String f;
    public final ArrayList<String> g;
    public final ArrayList<String> h;
    public final b5 i;
    public final os2 j;
    public final int k;
    public final c.d.b.a.a.t.a l;
    public final c.d.b.a.a.t.f m;
    public final y n;
    public final dg1 o;
    public final boolean p;
    public final c0 q;

    public mg1(lg1 lg1Var) {
        this.f6046e = lg1Var.f5846b;
        this.f = lg1Var.f5847c;
        this.q = lg1Var.r;
        ds2 ds2Var = lg1Var.f5845a;
        this.f6045d = new ds2(ds2Var.f4172b, ds2Var.f4173c, ds2Var.f4174d, ds2Var.f4175e, ds2Var.f, ds2Var.g, ds2Var.h, ds2Var.i || lg1Var.f5849e, ds2Var.j, ds2Var.k, ds2Var.l, ds2Var.m, ds2Var.n, ds2Var.o, ds2Var.p, ds2Var.q, ds2Var.r, ds2Var.s, ds2Var.t, ds2Var.u, ds2Var.v, ds2Var.w, c.d.b.a.a.v.b.g1.v(ds2Var.x));
        d2 d2Var = lg1Var.f5848d;
        b5 b5Var = null;
        if (d2Var == null) {
            b5 b5Var2 = lg1Var.h;
            d2Var = b5Var2 != null ? b5Var2.g : null;
        }
        this.f6042a = d2Var;
        ArrayList<String> arrayList = lg1Var.f;
        this.g = arrayList;
        this.h = lg1Var.g;
        if (arrayList != null && (b5Var = lg1Var.h) == null) {
            b5Var = new b5(new c.d.b.a.a.t.d(new c.d.b.a.a.t.d.a()));
        }
        this.i = b5Var;
        this.j = lg1Var.i;
        this.k = lg1Var.m;
        this.l = lg1Var.j;
        this.m = lg1Var.k;
        this.n = lg1Var.l;
        this.f6043b = lg1Var.n;
        this.o = new dg1(lg1Var.o);
        this.p = lg1Var.p;
        this.f6044c = lg1Var.q;
    }

    public final u6 a() {
        c.d.b.a.a.t.f fVar = this.m;
        if (fVar == null && this.l == null) {
            return null;
        }
        if (fVar != null) {
            IBinder iBinder = fVar.f3000d;
            if (iBinder == null) {
                return null;
            }
            int i = t6.f7415b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener");
            return iInterfaceQueryLocalInterface instanceof u6 ? (u6) iInterfaceQueryLocalInterface : new s6(iBinder);
        }
        IBinder iBinder2 = this.l.f2987c;
        if (iBinder2 == null) {
            return null;
        }
        int i2 = t6.f7415b;
        IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener");
        return iInterfaceQueryLocalInterface2 instanceof u6 ? (u6) iInterfaceQueryLocalInterface2 : new s6(iBinder2);
    }
}
