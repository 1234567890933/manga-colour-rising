package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class lt0 implements ck1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<vj1, String> f5916b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<vj1, String> f5917c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final lk1 f5918d;

    public lt0(Set<kt0> set, lk1 lk1Var) {
        this.f5918d = lk1Var;
        for (kt0 kt0Var : set) {
            this.f5916b.put(kt0Var.f5717a, "ttc");
            this.f5917c.put(kt0Var.f5718b, "ttc");
        }
    }

    @Override // c.d.b.a.e.a.ck1
    public final void a(vj1 vj1Var, String str) {
        lk1 lk1Var = this.f5918d;
        String strValueOf = String.valueOf(str);
        lk1Var.c(strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task."), "s.");
        if (this.f5917c.containsKey(vj1Var)) {
            lk1 lk1Var2 = this.f5918d;
            String strValueOf2 = String.valueOf(this.f5917c.get(vj1Var));
            lk1Var2.c(strValueOf2.length() != 0 ? "label.".concat(strValueOf2) : new String("label."), "s.");
        }
    }

    @Override // c.d.b.a.e.a.ck1
    public final void p(vj1 vj1Var, String str) {
    }

    @Override // c.d.b.a.e.a.ck1
    public final void t(vj1 vj1Var, String str) {
        lk1 lk1Var = this.f5918d;
        String strValueOf = String.valueOf(str);
        lk1Var.b(strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task."));
        if (this.f5916b.containsKey(vj1Var)) {
            lk1 lk1Var2 = this.f5918d;
            String strValueOf2 = String.valueOf(this.f5916b.get(vj1Var));
            lk1Var2.b(strValueOf2.length() != 0 ? "label.".concat(strValueOf2) : new String("label."));
        }
    }

    @Override // c.d.b.a.e.a.ck1
    public final void v(vj1 vj1Var, String str, Throwable th) {
        lk1 lk1Var = this.f5918d;
        String strValueOf = String.valueOf(str);
        lk1Var.c(strValueOf.length() != 0 ? "task.".concat(strValueOf) : new String("task."), "f.");
        if (this.f5917c.containsKey(vj1Var)) {
            lk1 lk1Var2 = this.f5918d;
            String strValueOf2 = String.valueOf(this.f5917c.get(vj1Var));
            lk1Var2.c(strValueOf2.length() != 0 ? "label.".concat(strValueOf2) : new String("label."), "f.");
        }
    }
}
