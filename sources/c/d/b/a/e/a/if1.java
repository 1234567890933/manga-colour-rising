package c.d.b.a.e.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class if1 implements us1<mj0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c31 f5170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jf1 f5171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kf1 f5172c;

    public if1(kf1 kf1Var, c31 c31Var, jf1 jf1Var) {
        this.f5172c = kf1Var;
        this.f5170a = c31Var;
        this.f5171b = jf1Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        pj0 pj0VarB = this.f5172c.f5633e.b();
        final xr2 xr2VarH0 = pj0VarB == null ? b.v.c.H0(th, null) : b.v.c.H0(th, pj0VarB.b().l);
        synchronized (this.f5172c) {
            try {
                if (pj0VarB != null) {
                    pj0VarB.a().K0(new s40(xr2VarH0));
                    this.f5172c.f5630b.execute(new Runnable(this, xr2VarH0) { // from class: c.d.b.a.e.a.hf1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final if1 f4977b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final xr2 f4978c;

                        {
                            this.f4977b = this;
                            this.f4978c = xr2VarH0;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if1 if1Var = this.f4977b;
                            if1Var.f5172c.f5632d.Q(this.f4978c);
                        }
                    });
                } else {
                    this.f5172c.f5632d.Q(xr2VarH0);
                    this.f5172c.c(this.f5171b).d().b().f.K0(k80.f5575a);
                }
                hu0.c(xr2VarH0.f8422b, th, "RewardedAdLoader.onFailure");
                this.f5170a.zza();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(mj0 mj0Var) {
        mj0 mj0Var2 = mj0Var;
        synchronized (this.f5172c) {
            mj0Var2.g.f6618b.f6207a.f = this.f5172c.f5632d;
            this.f5170a.b(mj0Var2);
            kf1 kf1Var = this.f5172c;
            Executor executor = kf1Var.f5630b;
            final bf1 bf1Var = kf1Var.f5632d;
            bf1Var.getClass();
            executor.execute(new Runnable(bf1Var) { // from class: c.d.b.a.e.a.gf1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final bf1 f4762b;

                {
                    this.f4762b = bf1Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f4762b.m();
                }
            });
            this.f5172c.f5632d.n();
        }
    }
}
