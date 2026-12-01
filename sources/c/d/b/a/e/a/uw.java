package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class uw implements l50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zg1 f7805b;

    public uw(zg1 zg1Var) {
        this.f7805b = zg1Var;
    }

    @Override // c.d.b.a.e.a.l50
    public final void k(Context context) {
        try {
            zg1 zg1Var = this.f7805b;
            Objects.requireNonNull(zg1Var);
            try {
                zg1Var.f8751a.m();
                if (context != null) {
                    zg1 zg1Var2 = this.f7805b;
                    Objects.requireNonNull(zg1Var2);
                    try {
                        zg1Var2.f8751a.R(new c.d.b.a.c.b(context));
                    } catch (Throwable th) {
                        throw new qg1(th);
                    }
                }
            } catch (Throwable th2) {
                throw new qg1(th2);
            }
        } catch (qg1 e2) {
            b.v.c.w1("Cannot invoke onResume for the mediation adapter.", e2);
        }
    }

    @Override // c.d.b.a.e.a.l50
    public final void n(Context context) {
        try {
            zg1 zg1Var = this.f7805b;
            Objects.requireNonNull(zg1Var);
            try {
                zg1Var.f8751a.i();
            } catch (Throwable th) {
                throw new qg1(th);
            }
        } catch (qg1 e2) {
            b.v.c.w1("Cannot invoke onDestroy for the mediation adapter.", e2);
        }
    }

    @Override // c.d.b.a.e.a.l50
    public final void s(Context context) {
        try {
            zg1 zg1Var = this.f7805b;
            Objects.requireNonNull(zg1Var);
            try {
                zg1Var.f8751a.k();
            } catch (Throwable th) {
                throw new qg1(th);
            }
        } catch (qg1 e2) {
            b.v.c.w1("Cannot invoke onPause for the mediation adapter.", e2);
        }
    }
}
