package c.d.b.a.f.b;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ na f9426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b5 f9427c;

    public g5(b5 b5Var, na naVar) {
        this.f9427c = b5Var;
        this.f9426b = naVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f9427c.f9305b.R();
        if (this.f9426b.f9630d.t() == null) {
            m9 m9Var = this.f9427c.f9305b;
            na naVar = this.f9426b;
            Objects.requireNonNull(m9Var);
            ba baVarY = m9Var.y(naVar.f9628b);
            if (baVarY != null) {
                m9Var.F(naVar, baVarY);
                return;
            }
            return;
        }
        m9 m9Var2 = this.f9427c.f9305b;
        na naVar2 = this.f9426b;
        Objects.requireNonNull(m9Var2);
        ba baVarY2 = m9Var2.y(naVar2.f9628b);
        if (baVarY2 != null) {
            m9Var2.q(naVar2, baVarY2);
        }
    }
}
