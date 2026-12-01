package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class xb0 implements q92<la0<v70>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lb0 f8336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Executor> f8337b;

    public xb0(lb0 lb0Var, w92<Executor> w92Var) {
        this.f8336a = lb0Var;
        this.f8337b = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        lb0 lb0Var = this.f8336a;
        Executor executorA = this.f8337b.a();
        final ir irVar = lb0Var.f5804b;
        return new la0(new v70(irVar) { // from class: c.d.b.a.e.a.kb0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ir f5586b;

            {
                this.f5586b = irVar;
            }

            @Override // c.d.b.a.e.a.v70
            public final void zza() {
                ir irVar2 = this.f5586b;
                if (irVar2.B() != null) {
                    irVar2.B().a();
                }
            }
        }, executorA);
    }
}
