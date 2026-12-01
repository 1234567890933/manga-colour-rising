package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class kf1 implements d31<mj0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f5630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct f5631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bf1 f5632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pd1<pj0, mj0> f5633e;
    public final ig1 f;

    @GuardedBy("this")
    public final lg1 g;

    @GuardedBy("this")
    public ct1<mj0> h;

    public kf1(Context context, Executor executor, ct ctVar, pd1<pj0, mj0> pd1Var, bf1 bf1Var, lg1 lg1Var, ig1 ig1Var) {
        this.f5629a = context;
        this.f5630b = executor;
        this.f5631c = ctVar;
        this.f5633e = pd1Var;
        this.f5632d = bf1Var;
        this.g = lg1Var;
        this.f = ig1Var;
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean a() {
        throw null;
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean b(ds2 ds2Var, String str, b31 b31Var, c31<? super mj0> c31Var) {
        if (str == null) {
            b.v.c.n1("Ad unit ID should not be null for rewarded video ad.");
            this.f5630b.execute(new Runnable(this) { // from class: c.d.b.a.e.a.ef1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final kf1 f4319b;

                {
                    this.f4319b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f4319b.f5632d.Q(b.v.c.d1(6, null, null));
                }
            });
        } else {
            ct1<mj0> ct1Var = this.h;
            if (ct1Var == null || ct1Var.isDone()) {
                hu0.i(this.f5629a, ds2Var.g);
                if (((Boolean) ct2.j.f.a(w2.g5)).booleanValue() && ds2Var.g) {
                    this.f5631c.z().b(true);
                }
                lg1 lg1Var = this.g;
                lg1Var.f5847c = str;
                lg1Var.f5846b = new hs2("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
                lg1Var.f5845a = ds2Var;
                mg1 mg1VarA = lg1Var.a();
                jf1 jf1Var = new jf1(null);
                jf1Var.f5394a = mg1VarA;
                ct1<mj0> ct1VarA = this.f5633e.a(new qd1(jf1Var, null), new od1(this) { // from class: c.d.b.a.e.a.ff1

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final kf1 f4541a;

                    {
                        this.f4541a = this;
                    }

                    @Override // c.d.b.a.e.a.od1
                    public final a40 a(nd1 nd1Var) {
                        return this.f4541a.c(nd1Var);
                    }
                });
                this.h = ct1VarA;
                if1 if1Var = new if1(this, c31Var, jf1Var);
                ct1VarA.d(new vs1(ct1VarA, if1Var), this.f5630b);
                return true;
            }
        }
        return false;
    }

    public final dv c(nd1 nd1Var) {
        dv dvVarT = this.f5631c.t();
        c40 c40Var = new c40();
        c40Var.f3838a = this.f5629a;
        c40Var.f3839b = ((jf1) nd1Var).f5394a;
        c40Var.f3841d = this.f;
        dvVarT.f4198b = new d40(c40Var);
        dvVarT.f4197a = new s80(new r80());
        return dvVarT;
    }
}
