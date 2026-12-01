package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class k31 implements d31<x00> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public final lg1 f5535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ct f5536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f5537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a31 f5538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    public l10 f5539e;

    public k31(ct ctVar, Context context, a31 a31Var, lg1 lg1Var) {
        this.f5536b = ctVar;
        this.f5537c = context;
        this.f5538d = a31Var;
        this.f5535a = lg1Var;
        lg1Var.q = a31Var.f3401b;
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean a() {
        l10 l10Var = this.f5539e;
        return l10Var != null && l10Var.f5761d;
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean b(ds2 ds2Var, String str, b31 b31Var, c31<? super x00> c31Var) {
        Executor executorF;
        Runnable runnable;
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        if (c.d.b.a.a.v.b.g1.h(this.f5537c) && ds2Var.t == null) {
            b.v.c.n1("Failed to load the ad because app ID is missing.");
            executorF = this.f5536b.f();
            runnable = new Runnable(this) { // from class: c.d.b.a.e.a.f31

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final k31 f4471b;

                {
                    this.f4471b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f4471b.f5538d.f3402c.Q(b.v.c.d1(4, null, null));
                }
            };
        } else {
            if (str != null) {
                hu0.i(this.f5537c, ds2Var.g);
                if (((Boolean) ct2.j.f.a(w2.g5)).booleanValue() && ds2Var.g) {
                    this.f5536b.z().b(true);
                }
                int i = ((e31) b31Var).f4246a;
                lg1 lg1Var = this.f5535a;
                lg1Var.f5845a = ds2Var;
                lg1Var.m = i;
                mg1 mg1VarA = lg1Var.a();
                y yVar = mg1VarA.n;
                if (yVar != null) {
                    m21 m21Var = this.f5538d.f3401b;
                    m21Var.f5964c.set(yVar);
                    m21Var.h.set(true);
                    m21Var.n();
                }
                zt ztVarS = this.f5536b.s();
                c40 c40Var = new c40();
                c40Var.f3838a = this.f5537c;
                c40Var.f3839b = mg1VarA;
                ztVarS.f8842b = new d40(c40Var);
                r80 r80Var = new r80();
                r80Var.d(this.f5538d.f3401b, this.f5536b.f());
                ztVarS.f8841a = new s80(r80Var);
                a31 a31Var = this.f5538d;
                ztVarS.f8843c = new uc0(a31Var.f3400a, a31Var.f3401b.a());
                ztVarS.f8844d = new vy(null);
                zc0 zc0VarD = ztVarS.d();
                this.f5536b.y().a(1);
                dt1 dt1Var = zm.f8791a;
                Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
                ScheduledExecutorService scheduledExecutorServiceG = this.f5536b.g();
                b20<e10> b20VarA = zc0VarD.a();
                ct1<e10> ct1VarC = b20VarA.c(b20VarA.b());
                l10 l10Var = new l10(dt1Var, scheduledExecutorServiceG, ct1VarC);
                this.f5539e = l10Var;
                ((ij1) ct1VarC).f5206d.d(new vs1(ct1VarC, new j10(l10Var, new j31(this, c31Var, zc0VarD))), dt1Var);
                return true;
            }
            b.v.c.n1("Ad unit ID should not be null for NativeAdLoader.");
            executorF = this.f5536b.f();
            runnable = new Runnable(this) { // from class: c.d.b.a.e.a.g31

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final k31 f4694b;

                {
                    this.f4694b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f4694b.f5538d.f3402c.Q(b.v.c.d1(6, null, null));
                }
            };
        }
        executorF.execute(runnable);
        return false;
    }
}
