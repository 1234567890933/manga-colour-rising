package c.d.b.a.e.a;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class m41 implements o81<n41> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f5977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mg1 f5978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tm f5979c;

    public m41(dt1 dt1Var, mg1 mg1Var, tm tmVar) {
        this.f5977a = dt1Var;
        this.f5978b = mg1Var;
        this.f5979c = tmVar;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<n41> zza() {
        return this.f5977a.d(new Callable(this) { // from class: c.d.b.a.e.a.l41

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final m41 f5770a;

            {
                this.f5770a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                m41 m41Var = this.f5770a;
                return new n41(m41Var.f5978b.j, m41Var.f5979c);
            }
        });
    }
}
