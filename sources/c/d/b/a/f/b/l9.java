package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class l9 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t9 f9574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m9 f9575c;

    public l9(m9 m9Var, t9 t9Var) {
        this.f9575c = m9Var;
        this.f9574b = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        m9 m9Var = this.f9575c;
        m9Var.j.n().b();
        g gVar = new g(m9Var);
        gVar.j();
        m9Var.f9604c = gVar;
        m9Var.j.g.f9322c = m9Var.f9602a;
        s8 s8Var = new s8(m9Var);
        s8Var.j();
        m9Var.i = s8Var;
        fa faVar = new fa(m9Var);
        faVar.j();
        m9Var.f = faVar;
        i7 i7Var = new i7(m9Var);
        i7Var.j();
        m9Var.h = i7Var;
        j9 j9Var = new j9(m9Var);
        j9Var.j();
        m9Var.f9606e = j9Var;
        m9Var.f9605d = new d4(m9Var);
        if (m9Var.o != m9Var.p) {
            m9Var.j.l().f.c("Not all upload components initialized", Integer.valueOf(m9Var.o), Integer.valueOf(m9Var.p));
        }
        m9Var.k = true;
        m9 m9Var2 = this.f9575c;
        m9Var2.j.n().b();
        m9Var2.K().i0();
        if (m9Var2.j.j().f9401e.a() == 0) {
            m9Var2.j.j().f9401e.b(m9Var2.j.n.a());
        }
        m9Var2.w();
    }
}
