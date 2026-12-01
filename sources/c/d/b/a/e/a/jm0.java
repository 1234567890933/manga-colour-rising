package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class jm0 implements b80, tr2, k50, w40 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wg1 f5444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xm0 f5445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hg1 f5446e;
    public final wf1 f;
    public final uu0 g;
    public Boolean h;
    public final boolean i = ((Boolean) ct2.j.f.a(w2.j4)).booleanValue();

    public jm0(Context context, wg1 wg1Var, xm0 xm0Var, hg1 hg1Var, wf1 wf1Var, uu0 uu0Var) {
        this.f5443b = context;
        this.f5444c = wg1Var;
        this.f5445d = xm0Var;
        this.f5446e = hg1Var;
        this.f = wf1Var;
        this.g = uu0Var;
    }

    @Override // c.d.b.a.e.a.b80
    public final void a() {
        if (b()) {
            c("adapter_impression").b();
        }
    }

    public final boolean b() {
        if (this.h == null) {
            synchronized (this) {
                try {
                    if (this.h == null) {
                        String str = (String) ct2.j.f.a(w2.S0);
                        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                        String strH = c.d.b.a.a.v.b.g1.H(this.f5443b);
                        boolean zMatches = false;
                        if (str != null) {
                            try {
                                zMatches = Pattern.matches(str, strH);
                            } catch (RuntimeException e2) {
                                am amVar = c.d.b.a.a.v.u.B.g;
                                ih.c(amVar.f3527e, amVar.f).a(e2, "CsiActionsListener.isPatternMatched");
                            }
                        }
                        this.h = Boolean.valueOf(zMatches);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.h.booleanValue();
    }

    public final wm0 c(String str) {
        wm0 wm0VarA = this.f5445d.a();
        wm0VarA.a(this.f5446e.f4989b.f4770b);
        wm0VarA.f8189a.put("aai", this.f.v);
        wm0VarA.f8189a.put("action", str);
        if (!this.f.s.isEmpty()) {
            wm0VarA.f8189a.put("ancn", this.f.s.get(0));
        }
        if (this.f.d0) {
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
            wm0VarA.f8189a.put("device_connectivity", true != c.d.b.a.a.v.b.g1.f(this.f5443b) ? "offline" : "online");
            wm0VarA.f8189a.put("event_timestamp", String.valueOf(uVar.j.a()));
            wm0VarA.f8189a.put("offline_ad", "1");
        }
        return wm0VarA;
    }

    public final void d(wm0 wm0Var) {
        if (!this.f.d0) {
            wm0Var.b();
            return;
        }
        cn0 cn0Var = wm0Var.f8190b.f8395a;
        xu0 xu0Var = new xu0(c.d.b.a.a.v.u.B.j.a(), this.f5446e.f4989b.f4770b.f8746b, cn0Var.f4378e.a(wm0Var.f8189a), 2);
        uu0 uu0Var = this.g;
        uu0Var.a(new su0(uu0Var, xu0Var));
    }

    @Override // c.d.b.a.e.a.w40
    public final void e() {
        if (this.i) {
            wm0 wm0VarC = c("ifts");
            wm0VarC.f8189a.put("reason", "blocked");
            wm0VarC.b();
        }
    }

    @Override // c.d.b.a.e.a.k50
    public final void i() {
        if (b() || this.f.d0) {
            d(c("impression"));
        }
    }

    @Override // c.d.b.a.e.a.b80
    public final void j() {
        if (b()) {
            c("adapter_shown").b();
        }
    }

    @Override // c.d.b.a.e.a.w40
    public final void p(kc0 kc0Var) {
        if (this.i) {
            wm0 wm0VarC = c("ifts");
            wm0VarC.f8189a.put("reason", "exception");
            if (!TextUtils.isEmpty(kc0Var.getMessage())) {
                wm0VarC.f8189a.put("msg", kc0Var.getMessage());
            }
            wm0VarC.b();
        }
    }

    @Override // c.d.b.a.e.a.w40
    public final void y(xr2 xr2Var) {
        xr2 xr2Var2;
        if (this.i) {
            wm0 wm0VarC = c("ifts");
            wm0VarC.f8189a.put("reason", "adapter");
            int i = xr2Var.f8422b;
            String str = xr2Var.f8423c;
            if (xr2Var.f8424d.equals("com.google.android.gms.ads") && (xr2Var2 = xr2Var.f8425e) != null && !xr2Var2.f8424d.equals("com.google.android.gms.ads")) {
                xr2 xr2Var3 = xr2Var.f8425e;
                i = xr2Var3.f8422b;
                str = xr2Var3.f8423c;
            }
            if (i >= 0) {
                wm0VarC.f8189a.put("arec", String.valueOf(i));
            }
            String strA = this.f5444c.a(str);
            if (strA != null) {
                wm0VarC.f8189a.put("areec", strA);
            }
            wm0VarC.b();
        }
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        if (this.f.d0) {
            d(c("click"));
        }
    }
}
