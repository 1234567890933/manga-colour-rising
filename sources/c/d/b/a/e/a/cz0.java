package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class cz0 implements pv0<mj0, zg1, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f4015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pj0 f4016c;

    public cz0(Context context, Executor executor, pj0 pj0Var) {
        this.f4014a = context;
        this.f4015b = executor;
        this.f4016c = pj0Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    @Override // c.d.b.a.e.a.pv0
    public final void a(hg1 hg1Var, wf1 wf1Var, kv0<zg1, ex0> kv0Var) {
        String strValueOf;
        String str;
        try {
            mg1 mg1Var = hg1Var.f4988a.f4324a;
            if (mg1Var.o.f4102a == 3) {
                zg1 zg1Var = kv0Var.f5730b;
                Context context = this.f4014a;
                ds2 ds2Var = mg1Var.f6045d;
                String string = wf1Var.u.toString();
                ed edVar = (ed) kv0Var.f5731c;
                Objects.requireNonNull(zg1Var);
                try {
                    zg1Var.f8751a.Y2(new c.d.b.a.c.b(context), ds2Var, string, edVar);
                    return;
                } catch (Throwable th) {
                    throw new qg1(th);
                }
            }
            zg1 zg1Var2 = kv0Var.f5730b;
            Context context2 = this.f4014a;
            ds2 ds2Var2 = mg1Var.f6045d;
            String string2 = wf1Var.u.toString();
            ed edVar2 = (ed) kv0Var.f5731c;
            Objects.requireNonNull(zg1Var2);
            try {
                zg1Var2.f8751a.N1(new c.d.b.a.c.b(context2), ds2Var2, string2, edVar2);
                return;
            } catch (Throwable th2) {
                throw new qg1(th2);
            }
        } catch (Exception e2) {
            strValueOf = String.valueOf(kv0Var.f5729a);
            if (strValueOf.length() != 0) {
                str = "Fail to load ad from adapter ".concat(strValueOf);
            } else {
                str = new String("Fail to load ad from adapter ");
            }
            b.v.c.w1(str, e2);
        }
        strValueOf = String.valueOf(kv0Var.f5729a);
        if (strValueOf.length() != 0) {
            str = "Fail to load ad from adapter ".concat(strValueOf);
        } else {
            str = new String("Fail to load ad from adapter ");
        }
        b.v.c.w1(str, e2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.pv0
    public final /* bridge */ /* synthetic */ mj0 b(hg1 hg1Var, wf1 wf1Var, final kv0 kv0Var) {
        nj0 nj0VarC = this.f4016c.c(new m10(hg1Var, wf1Var, kv0Var.f5729a), new oj0(new lc0(kv0Var) { // from class: c.d.b.a.e.a.bz0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final kv0 f3819a;

            {
                this.f3819a = kv0Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // c.d.b.a.e.a.lc0
            public final void a(boolean z, Context context) throws kc0 {
                kv0 kv0Var2 = this.f3819a;
                try {
                    ((zg1) kv0Var2.f5730b).b(z);
                    zg1 zg1Var = (zg1) kv0Var2.f5730b;
                    Objects.requireNonNull(zg1Var);
                    try {
                        zg1Var.f8751a.k3(new c.d.b.a.c.b(context));
                    } catch (Throwable th) {
                        throw new qg1(th);
                    }
                } catch (qg1 e2) {
                    throw new kc0(e2.getCause());
                }
            }
        }));
        nj0VarC.a().E0(new uw((zg1) kv0Var.f5730b), this.f4015b);
        ((ex0) kv0Var.f5731c).E3(nj0VarC.m());
        return nj0VarC.h();
    }
}
