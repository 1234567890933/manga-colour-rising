package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class px0 implements pv0<hb0, zg1, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dc0 f6773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tm f6774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f6775d;

    public px0(Context context, tm tmVar, dc0 dc0Var, Executor executor) {
        this.f6772a = context;
        this.f6774c = tmVar;
        this.f6773b = dc0Var;
        this.f6775d = executor;
    }

    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<zg1, ex0> kv0Var) throws qg1 {
        zg1 zg1Var = kv0Var.f5730b;
        Context context = this.f6772a;
        ds2 ds2Var = hg1Var.f4988a.f4324a.f6045d;
        String string = wf1Var.u.toString();
        String strK = c.d.b.a.a.v.b.h0.k(wf1Var.r);
        ed edVar = (ed) kv0Var.f5731c;
        Objects.requireNonNull(zg1Var);
        try {
            zg1Var.f8751a.m1(new c.d.b.a.c.b(context), ds2Var, string, strK, edVar);
        } catch (Throwable th) {
            throw new qg1(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.pv0
    public final /* bridge */ /* synthetic */ hb0 b(hg1 hg1Var, wf1 wf1Var, final kv0 kv0Var) {
        ib0 ib0VarC = this.f6773b.c(new m10(hg1Var, wf1Var, kv0Var.f5729a), new lb0(new lc0(this, kv0Var) { // from class: c.d.b.a.e.a.ox0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final px0 f6564a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final kv0 f6565b;

            {
                this.f6564a = this;
                this.f6565b = kv0Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // c.d.b.a.e.a.lc0
            public final void a(boolean z, Context context) throws kc0 {
                px0 px0Var = this.f6564a;
                kv0 kv0Var2 = this.f6565b;
                Objects.requireNonNull(px0Var);
                try {
                    ((zg1) kv0Var2.f5730b).b(z);
                    if (px0Var.f6774c.f7521d < ((Integer) ct2.j.f.a(w2.q0)).intValue()) {
                        zg1 zg1Var = (zg1) kv0Var2.f5730b;
                        Objects.requireNonNull(zg1Var);
                        try {
                            zg1Var.f8751a.f();
                            return;
                        } catch (Throwable th) {
                            throw new qg1(th);
                        }
                    }
                    zg1 zg1Var2 = (zg1) kv0Var2.f5730b;
                    Objects.requireNonNull(zg1Var2);
                    try {
                        zg1Var2.f8751a.L1(new c.d.b.a.c.b(context));
                        return;
                    } catch (Throwable th2) {
                        throw new qg1(th2);
                    }
                } catch (qg1 e2) {
                    b.v.c.s1("Cannot show interstitial.");
                    throw new kc0(e2.getCause());
                }
                b.v.c.s1("Cannot show interstitial.");
                throw new kc0(e2.getCause());
            }
        }, null));
        ib0VarC.a().E0(new uw((zg1) kv0Var.f5730b), this.f6775d);
        ((ex0) kv0Var.f5731c).E3(ib0VarC.f());
        return ib0VarC.h();
    }
}
