package c.d.b.a.e.a;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class q61 implements o81<r61> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f6820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vf1 f6821b;

    public q61(dt1 dt1Var, vf1 vf1Var) {
        this.f6820a = dt1Var;
        this.f6821b = vf1Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<r61> zza() {
        return this.f6820a.d(new Callable(this) { // from class: c.d.b.a.e.a.p61

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final q61 f6612a;

            {
                this.f6612a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new r61(this.f6612a.f6821b);
            }
        });
    }
}
