package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class s11 implements c31<yy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t11 f7195a;

    public s11(t11 t11Var) {
        this.f7195a = t11Var;
    }

    @Override // c.d.b.a.e.a.c31
    public final /* synthetic */ void b(yy yyVar) {
        yy yyVar2 = yyVar;
        synchronized (this.f7195a) {
            yy yyVar3 = this.f7195a.h;
            if (yyVar3 != null) {
                yyVar3.b();
            }
            this.f7195a.h = yyVar2;
            yyVar2.a();
        }
    }

    @Override // c.d.b.a.e.a.c31
    public final void zza() {
        synchronized (this.f7195a) {
            this.f7195a.h = null;
        }
    }
}
