package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class et0 implements j70, e60, u40 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lk1 f4408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mk1 f4409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final em f4410d;

    public et0(lk1 lk1Var, mk1 mk1Var, em emVar) {
        this.f4408b = lk1Var;
        this.f4409c = mk1Var;
        this.f4410d = emVar;
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(xr2 xr2Var) {
        lk1 lk1Var = this.f4408b;
        lk1Var.f5877a.put("action", "ftl");
        lk1Var.f5877a.put("ftl", String.valueOf(xr2Var.f8422b));
        lk1Var.f5877a.put("ed", xr2Var.f8424d);
        this.f4409c.b(this.f4408b);
    }

    @Override // c.d.b.a.e.a.j70
    public final void R(hg1 hg1Var) {
        this.f4408b.d(hg1Var, this.f4410d);
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        mk1 mk1Var = this.f4409c;
        lk1 lk1Var = this.f4408b;
        lk1Var.f5877a.put("action", "loaded");
        mk1Var.b(lk1Var);
    }

    @Override // c.d.b.a.e.a.j70
    public final void z0(xh xhVar) {
        lk1 lk1Var = this.f4408b;
        Bundle bundle = xhVar.f8371b;
        Objects.requireNonNull(lk1Var);
        if (bundle.containsKey("cnt")) {
            lk1Var.f5877a.put("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            lk1Var.f5877a.put("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }
}
