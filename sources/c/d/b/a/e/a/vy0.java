package c.d.b.a.e.a;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class vy0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wg1 f8056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rk0 f8057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xm0 f8058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mk1 f8059d;

    public vy0(wg1 wg1Var, rk0 rk0Var, xm0 xm0Var, mk1 mk1Var) {
        this.f8056a = wg1Var;
        this.f8057b = rk0Var;
        this.f8058c = xm0Var;
        this.f8059d = mk1Var;
    }

    public final void a(zf1 zf1Var, wf1 wf1Var, int i, @Nullable lv0 lv0Var, long j) {
        if (((Boolean) ct2.j.f.a(w2.Z4)).booleanValue()) {
            lk1 lk1VarA = lk1.a("adapter_status");
            lk1VarA.e(zf1Var);
            lk1VarA.f5877a.put("aai", wf1Var.v);
            lk1VarA.f5877a.put("adapter_l", String.valueOf(j));
            lk1VarA.f5877a.put("sc", Integer.toString(i));
            if (lv0Var != null) {
                lk1VarA.f5877a.put("arec", Integer.toString(lv0Var.f5923c.f8422b));
                String strA = this.f8056a.a(lv0Var.getMessage());
                if (strA != null) {
                    lk1VarA.f5877a.put("areec", strA);
                }
            }
            qk0 qk0VarA = this.f8057b.a(wf1Var.s);
            if (qk0VarA != null) {
                lk1VarA.f5877a.put("ancn", qk0VarA.f6897a);
                gf gfVar = qk0VarA.f6898b;
                if (gfVar != null) {
                    lk1VarA.f5877a.put("adapter_v", gfVar.toString());
                }
                gf gfVar2 = qk0VarA.f6899c;
                if (gfVar2 != null) {
                    lk1VarA.f5877a.put("adapter_sv", gfVar2.toString());
                }
            }
            this.f8059d.b(lk1VarA);
            return;
        }
        wm0 wm0VarA = this.f8058c.a();
        wm0VarA.f8189a.put("gqi", zf1Var.f8746b);
        wm0VarA.f8189a.put("aai", wf1Var.v);
        wm0VarA.f8189a.put("action", "adapter_status");
        wm0VarA.f8189a.put("adapter_l", String.valueOf(j));
        wm0VarA.f8189a.put("sc", Integer.toString(i));
        if (lv0Var != null) {
            wm0VarA.f8189a.put("arec", Integer.toString(lv0Var.f5923c.f8422b));
            String strA2 = this.f8056a.a(lv0Var.getMessage());
            if (strA2 != null) {
                wm0VarA.f8189a.put("areec", strA2);
            }
        }
        qk0 qk0VarA2 = this.f8057b.a(wf1Var.s);
        if (qk0VarA2 != null) {
            wm0VarA.f8189a.put("ancn", qk0VarA2.f6897a);
            gf gfVar3 = qk0VarA2.f6898b;
            if (gfVar3 != null) {
                wm0VarA.f8189a.put("adapter_v", gfVar3.toString());
            }
            gf gfVar4 = qk0VarA2.f6899c;
            if (gfVar4 != null) {
                wm0VarA.f8189a.put("adapter_sv", gfVar4.toString());
            }
        }
        wm0VarA.b();
    }
}
