package c.d.b.a.e.a;

import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class ty0 implements us1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f7587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wf1 f7589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zf1 f7590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uy0 f7591e;

    public ty0(uy0 uy0Var, long j, String str, wf1 wf1Var, zf1 zf1Var) {
        this.f7591e = uy0Var;
        this.f7587a = j;
        this.f7588b = str;
        this.f7589c = wf1Var;
        this.f7590d = zf1Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        int i;
        xr2 xr2Var;
        long jC = this.f7591e.f7817a.c() - this.f7587a;
        if (th instanceof TimeoutException) {
            i = 2;
        } else if (th instanceof jy0) {
            i = 3;
        } else if (th instanceof CancellationException) {
            i = 4;
        } else if (th instanceof qg1) {
            i = 5;
        } else {
            i = ((th instanceof wp0) && b.v.c.m0(th).f8422b == 3) ? 1 : 6;
        }
        uy0.a(this.f7591e, this.f7588b, i, jC, this.f7589c.a0);
        uy0 uy0Var = this.f7591e;
        if (uy0Var.f7820d) {
            uy0Var.f7818b.a(this.f7590d, this.f7589c, i, th instanceof lv0 ? (lv0) th : null, jC);
        }
        if (((Boolean) ct2.j.f.a(w2.O4)).booleanValue()) {
            xr2 xr2VarM0 = b.v.c.m0(th);
            int i2 = xr2VarM0.f8422b;
            if ((i2 == 3 || i2 == 0) && (xr2Var = xr2VarM0.f8425e) != null && !xr2Var.f8424d.equals("com.google.android.gms.ads")) {
                xr2VarM0 = b.v.c.m0(new lv0(13, xr2VarM0.f8425e));
            }
            this.f7591e.f7821e.a(this.f7589c, jC, xr2VarM0);
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(Object obj) {
        long jC = this.f7591e.f7817a.c() - this.f7587a;
        uy0.a(this.f7591e, this.f7588b, 0, jC, this.f7589c.a0);
        uy0 uy0Var = this.f7591e;
        if (uy0Var.f7820d) {
            uy0Var.f7818b.a(this.f7590d, this.f7589c, 0, null, jC);
        }
        if (((Boolean) ct2.j.f.a(w2.O4)).booleanValue()) {
            this.f7591e.f7821e.a(this.f7589c, jC, null);
        }
    }
}
