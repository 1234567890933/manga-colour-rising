package c.d.b.a.e.a;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class tp0 implements u40, e60, c.d.b.a.a.v.a.r, ss {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tm f7552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kp0 f7553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ir f7554e;
    public boolean f;
    public boolean g;
    public long h;
    public p0 i;
    public boolean j;

    public tp0(Context context, tm tmVar) {
        this.f7551b = context;
        this.f7552c = tmVar;
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(xr2 xr2Var) {
        d();
    }

    @Override // c.d.b.a.a.v.a.r
    public final void R2() {
    }

    @Override // c.d.b.a.e.a.ss
    public final synchronized void a(boolean z) {
        try {
            if (z) {
                b.v.c.w0("Ad inspector loaded.");
                this.f = true;
                d();
            } else {
                b.v.c.t1("Ad inspector failed to load.");
                try {
                    p0 p0Var = this.i;
                    if (p0Var != null) {
                        p0Var.W(b.v.c.d1(16, null, null));
                    }
                } catch (RemoteException unused) {
                }
                this.j = true;
                this.f7554e.destroy();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(p0 p0Var, g8 g8Var) {
        if (c(p0Var)) {
            try {
                c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                ur urVar = uVar.f3185d;
                ir irVarA = ur.a(this.f7551b, ws.b(), "", false, false, null, null, this.f7552c, null, null, null, new yn2(), null, null);
                this.f7554e = irVarA;
                us usVarL0 = irVarA.L0();
                if (usVarL0 == null) {
                    b.v.c.t1("Failed to obtain a web view for the ad inspector");
                    try {
                        p0Var.W(b.v.c.d1(16, "Failed to obtain a web view for the ad inspector", null));
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                this.i = p0Var;
                ((pr) usVarL0).b(null, null, null, null, null, false, null, null, null, null, null, null, null, null, g8Var);
                ((pr) usVarL0).h = this;
                this.f7554e.loadUrl((String) ct2.j.f.a(w2.h5));
                c.d.b.a.a.v.a.p.a(this.f7551b, new AdOverlayInfoParcel(this, this.f7554e, this.f7552c), true);
                this.h = uVar.j.a();
            } catch (tr e2) {
                b.v.c.w1("Failed to obtain a web view for the ad inspector", e2);
                try {
                    p0Var.W(b.v.c.d1(16, "Failed to obtain a web view for the ad inspector", null));
                } catch (RemoteException unused2) {
                }
            }
        }
    }

    public final synchronized boolean c(p0 p0Var) {
        o2<Boolean> o2Var = w2.g5;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            b.v.c.t1("Ad inspector had an internal error.");
            try {
                p0Var.W(b.v.c.d1(15, null, null));
            } catch (RemoteException unused) {
            }
            return false;
        }
        if (this.f7553d == null) {
            b.v.c.t1("Ad inspector had an internal error.");
            try {
                p0Var.W(b.v.c.d1(15, null, null));
            } catch (RemoteException unused2) {
            }
            return false;
        }
        if (!this.f && !this.g) {
            if (c.d.b.a.a.v.u.B.j.a() >= this.h + ((long) ((Integer) ct2Var.f.a(w2.j5)).intValue())) {
                return true;
            }
        }
        b.v.c.t1("Ad inspector cannot be opened because it is already open.");
        try {
            p0Var.W(b.v.c.d1(18, null, null));
        } catch (RemoteException unused3) {
        }
        return false;
    }

    public final synchronized void d() {
        if (this.f && this.g) {
            zm.f8795e.execute(new Runnable(this) { // from class: c.d.b.a.e.a.sp0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final tp0 f7342b;

                {
                    this.f7342b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    tp0 tp0Var = this.f7342b;
                    ir irVar = tp0Var.f7554e;
                    kp0 kp0Var = tp0Var.f7553d;
                    Objects.requireNonNull(kp0Var);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("platform", "ANDROID");
                        jSONObject.put("internalSdkVersion", kp0Var.f);
                        jSONObject.put("adapters", kp0Var.f5690d.a());
                        long j = kp0Var.i;
                        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                        if (j < uVar.j.b() / 1000) {
                            kp0Var.h = "{}";
                        }
                        jSONObject.put("networkExtras", kp0Var.h);
                        jSONObject.put("adSlots", kp0Var.f());
                        jSONObject.put("appInfo", kp0Var.f5691e.a());
                        jSONObject.put("cld", new JSONObject(((c.d.b.a.a.v.b.y0) uVar.g.e()).p().f8183e));
                    } catch (JSONException unused) {
                    }
                    irVar.K("window.inspectorInfo", jSONObject.toString());
                }
            });
        }
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void f3(int i) {
        this.f7554e.destroy();
        if (!this.j) {
            b.v.c.w0("Inspector closed.");
            p0 p0Var = this.i;
            if (p0Var != null) {
                try {
                    p0Var.W(null);
                } catch (RemoteException unused) {
                }
            }
        }
        this.g = false;
        this.f = false;
        this.h = 0L;
        this.j = false;
        this.i = null;
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void h0() {
        this.g = true;
        d();
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        d();
    }

    @Override // c.d.b.a.a.v.a.r
    public final void n3() {
    }

    @Override // c.d.b.a.a.v.a.r
    public final void p2() {
    }
}
