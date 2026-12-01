package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zk1 implements mk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk1 f8778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uk1 f8779b;

    public zk1(wk1 wk1Var, uk1 uk1Var) {
        this.f8778a = wk1Var;
        this.f8779b = uk1Var;
    }

    @Override // c.d.b.a.e.a.mk1
    public final String a(lk1 lk1Var) {
        wk1 wk1Var = this.f8778a;
        Map<String, String> mapF = lk1Var.f();
        this.f8779b.a(mapF);
        return wk1Var.a(mapF);
    }

    @Override // c.d.b.a.e.a.mk1
    public final void b(lk1 lk1Var) {
    }
}
