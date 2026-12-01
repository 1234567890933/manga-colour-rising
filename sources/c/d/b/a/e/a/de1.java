package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class de1 implements d31<hb0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f4088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct f4089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m21 f4090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bf1 f4091e;
    public o3 f;

    @GuardedBy("this")
    public final lg1 g;

    @GuardedBy("this")
    public ct1<hb0> h;

    public de1(Context context, Executor executor, ct ctVar, m21 m21Var, bf1 bf1Var, lg1 lg1Var) {
        this.f4087a = context;
        this.f4088b = executor;
        this.f4089c = ctVar;
        this.f4090d = m21Var;
        this.g = lg1Var;
        this.f4091e = bf1Var;
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean a() {
        ct1<hb0> ct1Var = this.h;
        return (ct1Var == null || ct1Var.isDone()) ? false : true;
    }

    @Override // c.d.b.a.e.a.d31
    public final boolean b(ds2 ds2Var, String str, b31 b31Var, c31<? super hb0> c31Var) {
        dc0 dc0VarD;
        if (str == null) {
            b.v.c.n1("Ad unit ID should not be null for interstitial ad.");
            this.f4088b.execute(new Runnable(this) { // from class: c.d.b.a.e.a.xd1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final de1 f8347b;

                {
                    this.f8347b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f8347b.f4090d.Q(b.v.c.d1(6, null, null));
                }
            });
            return false;
        }
        if (a()) {
            return false;
        }
        o2<Boolean> o2Var = w2.g5;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && ds2Var.g) {
            this.f4089c.z().b(true);
        }
        hs2 hs2Var = ((wd1) b31Var).f8131a;
        lg1 lg1Var = this.g;
        lg1Var.f5847c = str;
        lg1Var.f5846b = hs2Var;
        lg1Var.f5845a = ds2Var;
        mg1 mg1VarA = lg1Var.a();
        if (((Boolean) ct2Var.f.a(w2.H4)).booleanValue()) {
            vu vuVarQ = this.f4089c.q();
            c40 c40Var = new c40();
            c40Var.f3838a = this.f4087a;
            c40Var.f3839b = mg1VarA;
            vuVarQ.f8029b = new d40(c40Var);
            r80 r80Var = new r80();
            r80Var.g(this.f4090d, this.f4088b);
            r80Var.d(this.f4090d, this.f4088b);
            vuVarQ.f8028a = new s80(r80Var);
            vuVarQ.f8030c = new v01(this.f);
            dc0VarD = vuVarQ.d();
        } else {
            r80 r80Var2 = new r80();
            bf1 bf1Var = this.f4091e;
            if (bf1Var != null) {
                r80Var2.f7029d.add(new la0<>(bf1Var, this.f4088b));
                r80Var2.b(this.f4091e, this.f4088b);
                r80Var2.c(this.f4091e, this.f4088b);
            }
            vu vuVarQ2 = this.f4089c.q();
            c40 c40Var2 = new c40();
            c40Var2.f3838a = this.f4087a;
            c40Var2.f3839b = mg1VarA;
            vuVarQ2.f8029b = new d40(c40Var2);
            r80Var2.g(this.f4090d, this.f4088b);
            r80Var2.a(this.f4090d, this.f4088b);
            r80Var2.b(this.f4090d, this.f4088b);
            r80Var2.c(this.f4090d, this.f4088b);
            r80Var2.e(this.f4090d, this.f4088b);
            r80Var2.d(this.f4090d, this.f4088b);
            r80Var2.f(this.f4090d, this.f4088b);
            r80Var2.k.add(new la0<>(this.f4090d, this.f4088b));
            vuVarQ2.f8028a = new s80(r80Var2);
            vuVarQ2.f8030c = new v01(this.f);
            dc0VarD = vuVarQ2.d();
        }
        b20<hb0> b20VarB = dc0VarD.b();
        ct1<hb0> ct1VarC = b20VarB.c(b20VarB.b());
        this.h = ct1VarC;
        ce1 ce1Var = new ce1(this, c31Var, dc0VarD);
        Executor executor = this.f4088b;
        ((ij1) ct1VarC).f5206d.d(new vs1(ct1VarC, ce1Var), executor);
        return true;
    }
}
