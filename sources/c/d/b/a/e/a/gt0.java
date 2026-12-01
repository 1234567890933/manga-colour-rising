package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class gt0 implements z90 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mk1 f4856e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4853b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4854c = false;
    public final c.d.b.a.a.v.b.v0 f = c.d.b.a.a.v.u.B.g.e();

    public gt0(String str, mk1 mk1Var) {
        this.f4855d = str;
        this.f4856e = mk1Var;
    }

    @Override // c.d.b.a.e.a.z90
    public final void O(String str, String str2) {
        mk1 mk1Var = this.f4856e;
        lk1 lk1VarA = a("adapter_init_finished");
        lk1VarA.f5877a.put("ancn", str);
        lk1VarA.f5877a.put("rqe", str2);
        mk1Var.b(lk1VarA);
    }

    public final lk1 a(String str) {
        String str2 = this.f.C() ? "" : this.f4855d;
        lk1 lk1VarA = lk1.a(str);
        lk1VarA.f5877a.put("tms", Long.toString(c.d.b.a.a.v.u.B.j.c(), 10));
        lk1VarA.f5877a.put("tid", str2);
        return lk1VarA;
    }

    @Override // c.d.b.a.e.a.z90
    public final synchronized void c() {
        if (this.f4854c) {
            return;
        }
        this.f4856e.b(a("init_finished"));
        this.f4854c = true;
    }

    @Override // c.d.b.a.e.a.z90
    public final synchronized void e() {
        if (this.f4853b) {
            return;
        }
        this.f4856e.b(a("init_started"));
        this.f4853b = true;
    }

    @Override // c.d.b.a.e.a.z90
    public final void g(String str) {
        mk1 mk1Var = this.f4856e;
        lk1 lk1VarA = a("adapter_init_started");
        lk1VarA.f5877a.put("ancn", str);
        mk1Var.b(lk1VarA);
    }

    @Override // c.d.b.a.e.a.z90
    public final void t(String str) {
        mk1 mk1Var = this.f4856e;
        lk1 lk1VarA = a("adapter_init_finished");
        lk1VarA.f5877a.put("ancn", str);
        mk1Var.b(lk1VarA);
    }
}
