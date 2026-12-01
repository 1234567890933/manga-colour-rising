package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class sk1 implements mk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk1 f7309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uk1 f7310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ik1 f7311c;

    public sk1(ik1 ik1Var, wk1 wk1Var, uk1 uk1Var) {
        this.f7311c = ik1Var;
        this.f7309a = wk1Var;
        this.f7310b = uk1Var;
    }

    @Override // c.d.b.a.e.a.mk1
    public final String a(lk1 lk1Var) {
        wk1 wk1Var = this.f7309a;
        Map<String, String> mapF = lk1Var.f();
        this.f7310b.a(mapF);
        return wk1Var.a(mapF);
    }

    @Override // c.d.b.a.e.a.mk1
    public final void b(lk1 lk1Var) {
        final ik1 ik1Var = this.f7311c;
        final String strA = a(lk1Var);
        ik1Var.f5213a.execute(new Runnable(ik1Var, strA) { // from class: c.d.b.a.e.a.hk1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ik1 f5023b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f5024c;

            {
                this.f5023b = ik1Var;
                this.f5024c = strA;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ik1 ik1Var2 = this.f5023b;
                ik1Var2.f5214b.g(this.f5024c);
            }
        });
    }
}
