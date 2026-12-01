package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class r7 extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s7 f9706e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(s7 s7Var, v5 v5Var) {
        super(v5Var);
        this.f9706e = s7Var;
    }

    @Override // c.d.b.a.f.b.i
    public final void a() {
        s7 s7Var = this.f9706e;
        s7Var.b();
        if (s7Var.B()) {
            s7Var.l().n.a("Inactivity, disconnecting from the service");
            s7Var.D();
        }
    }
}
