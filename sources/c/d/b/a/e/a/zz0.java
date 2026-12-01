package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zz0 implements pv0<mj0, zg1, fx0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f8872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pj0 f8873c;

    public zz0(Context context, Executor executor, pj0 pj0Var) {
        this.f8871a = context;
        this.f8872b = executor;
        this.f8873c = pj0Var;
    }

    public static final void c(hg1 hg1Var, wf1 wf1Var, kv0<zg1, fx0> kv0Var) {
        try {
            zg1 zg1Var = kv0Var.f5730b;
            ds2 ds2Var = hg1Var.f4988a.f4324a.f6045d;
            String string = wf1Var.u.toString();
            Objects.requireNonNull(zg1Var);
            try {
                zg1Var.f8751a.y3(ds2Var, string);
            } catch (Throwable th) {
                throw new qg1(th);
            }
        } catch (Exception e2) {
            String strValueOf = String.valueOf(kv0Var.f5729a);
            b.v.c.w1(strValueOf.length() != 0 ? "Fail to load ad from adapter ".concat(strValueOf) : new String("Fail to load ad from adapter "), e2);
        }
    }

    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<zg1, fx0> kv0Var) throws qg1 {
        if (kv0Var.f5730b.a()) {
            c(hg1Var, wf1Var, kv0Var);
            return;
        }
        xz0 xz0Var = new xz0(this, hg1Var, wf1Var, kv0Var);
        fx0 fx0Var = (fx0) kv0Var.f5731c;
        synchronized (fx0Var) {
            fx0Var.f4662d = xz0Var;
        }
        zg1 zg1Var = kv0Var.f5730b;
        Context context = this.f8871a;
        ds2 ds2Var = hg1Var.f4988a.f4324a.f6045d;
        vi viVar = (vi) kv0Var.f5731c;
        String string = wf1Var.u.toString();
        Objects.requireNonNull(zg1Var);
        try {
            zg1Var.f8751a.K1(new c.d.b.a.c.b(context), ds2Var, null, viVar, string);
        } catch (Throwable th) {
            throw new qg1(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.pv0
    public final mj0 b(hg1 hg1Var, wf1 wf1Var, final kv0 kv0Var) {
        nj0 nj0VarC = this.f8873c.c(new m10(hg1Var, wf1Var, kv0Var.f5729a), new oj0(new lc0(kv0Var) { // from class: c.d.b.a.e.a.tz0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final kv0 f7593a;

            {
                this.f7593a = kv0Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // c.d.b.a.e.a.lc0
            public final void a(boolean z, Context context) throws kc0 {
                kv0 kv0Var2 = this.f7593a;
                try {
                    ((zg1) kv0Var2.f5730b).b(z);
                    zg1 zg1Var = (zg1) kv0Var2.f5730b;
                    Objects.requireNonNull(zg1Var);
                    try {
                        zg1Var.f8751a.n();
                    } catch (Throwable th) {
                        throw new qg1(th);
                    }
                } catch (qg1 e2) {
                    b.v.c.w1("Cannot show rewarded video.", e2);
                    throw new kc0(e2.getCause());
                }
            }
        }));
        nj0VarC.a().E0(new uw((zg1) kv0Var.f5730b), this.f8872b);
        y50 y50VarB = nj0VarC.b();
        p40 p40VarC = nj0VarC.c();
        v60 v60VarI = nj0VarC.i();
        xa0 xa0VarK = nj0VarC.k();
        fx0 fx0Var = (fx0) kv0Var.f5731c;
        yz0 yz0Var = new yz0(v60VarI, p40VarC, y50VarB, xa0VarK);
        synchronized (fx0Var) {
            fx0Var.f4660b = yz0Var;
        }
        return nj0VarC.h();
    }
}
