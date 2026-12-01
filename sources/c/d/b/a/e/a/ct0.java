package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class ct0 implements b80, tr2, k50, w40 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wg1 f3973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hg1 f3974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wf1 f3975e;
    public final uu0 f;
    public Boolean g;
    public final boolean h = ((Boolean) ct2.j.f.a(w2.j4)).booleanValue();
    public final mk1 i;
    public final String j;

    public ct0(Context context, wg1 wg1Var, hg1 hg1Var, wf1 wf1Var, uu0 uu0Var, mk1 mk1Var, String str) {
        this.f3972b = context;
        this.f3973c = wg1Var;
        this.f3974d = hg1Var;
        this.f3975e = wf1Var;
        this.f = uu0Var;
        this.i = mk1Var;
        this.j = str;
    }

    @Override // c.d.b.a.e.a.b80
    public final void a() {
        if (b()) {
            this.i.b(c("adapter_impression"));
        }
    }

    public final boolean b() {
        if (this.g == null) {
            synchronized (this) {
                try {
                    if (this.g == null) {
                        String str = (String) ct2.j.f.a(w2.S0);
                        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                        String strH = c.d.b.a.a.v.b.g1.H(this.f3972b);
                        boolean zMatches = false;
                        if (str != null) {
                            try {
                                zMatches = Pattern.matches(str, strH);
                            } catch (RuntimeException e2) {
                                am amVar = c.d.b.a.a.v.u.B.g;
                                ih.c(amVar.f3527e, amVar.f).a(e2, "CsiActionsListener.isPatternMatched");
                            }
                        }
                        this.g = Boolean.valueOf(zMatches);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.g.booleanValue();
    }

    public final lk1 c(String str) {
        lk1 lk1VarA = lk1.a(str);
        lk1VarA.d(this.f3974d, null);
        lk1VarA.f5877a.put("aai", this.f3975e.v);
        lk1VarA.f5877a.put("request_id", this.j);
        if (!this.f3975e.s.isEmpty()) {
            lk1VarA.f5877a.put("ancn", this.f3975e.s.get(0));
        }
        if (this.f3975e.d0) {
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
            lk1VarA.f5877a.put("device_connectivity", true != c.d.b.a.a.v.b.g1.f(this.f3972b) ? "offline" : "online");
            lk1VarA.f5877a.put("event_timestamp", String.valueOf(uVar.j.a()));
            lk1VarA.f5877a.put("offline_ad", "1");
        }
        return lk1VarA;
    }

    public final void d(lk1 lk1Var) {
        if (!this.f3975e.d0) {
            this.i.b(lk1Var);
            return;
        }
        xu0 xu0Var = new xu0(c.d.b.a.a.v.u.B.j.a(), this.f3974d.f4989b.f4770b.f8746b, this.i.a(lk1Var), 2);
        uu0 uu0Var = this.f;
        uu0Var.a(new su0(uu0Var, xu0Var));
    }

    @Override // c.d.b.a.e.a.w40
    public final void e() {
        if (this.h) {
            mk1 mk1Var = this.i;
            lk1 lk1VarC = c("ifts");
            lk1VarC.f5877a.put("reason", "blocked");
            mk1Var.b(lk1VarC);
        }
    }

    @Override // c.d.b.a.e.a.k50
    public final void i() {
        if (b() || this.f3975e.d0) {
            d(c("impression"));
        }
    }

    @Override // c.d.b.a.e.a.b80
    public final void j() {
        if (b()) {
            this.i.b(c("adapter_shown"));
        }
    }

    @Override // c.d.b.a.e.a.w40
    public final void p(kc0 kc0Var) {
        if (this.h) {
            lk1 lk1VarC = c("ifts");
            lk1VarC.f5877a.put("reason", "exception");
            if (!TextUtils.isEmpty(kc0Var.getMessage())) {
                lk1VarC.f5877a.put("msg", kc0Var.getMessage());
            }
            this.i.b(lk1VarC);
        }
    }

    @Override // c.d.b.a.e.a.w40
    public final void y(xr2 xr2Var) {
        xr2 xr2Var2;
        if (this.h) {
            int i = xr2Var.f8422b;
            String str = xr2Var.f8423c;
            if (xr2Var.f8424d.equals("com.google.android.gms.ads") && (xr2Var2 = xr2Var.f8425e) != null && !xr2Var2.f8424d.equals("com.google.android.gms.ads")) {
                xr2 xr2Var3 = xr2Var.f8425e;
                i = xr2Var3.f8422b;
                str = xr2Var3.f8423c;
            }
            String strA = this.f3973c.a(str);
            lk1 lk1VarC = c("ifts");
            lk1VarC.f5877a.put("reason", "adapter");
            if (i >= 0) {
                lk1VarC.f5877a.put("arec", String.valueOf(i));
            }
            if (strA != null) {
                lk1VarC.f5877a.put("areec", strA);
            }
            this.i.b(lk1VarC);
        }
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        if (this.f3975e.d0) {
            d(c("click"));
        }
    }
}
