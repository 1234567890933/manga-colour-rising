package c.d.b.a.e.a;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class ms1<V> extends bs1<Object, V> {
    public ls1<?> q;

    public ms1(hq1<? extends ct1<?>> hq1Var, boolean z, Executor executor, Callable<V> callable) {
        super(hq1Var, z, false);
        this.q = new ls1(this, callable, executor);
        J();
    }

    @Override // c.d.b.a.e.a.bs1
    public final void E(int i) {
        this.m = null;
        if (i == 1) {
            this.q = null;
        }
    }

    @Override // c.d.b.a.e.a.bs1
    public final void K(int i, @NullableDecl Object obj) {
    }

    @Override // c.d.b.a.e.a.bs1
    public final void L() {
        ls1<?> ls1Var = this.q;
        if (ls1Var != null) {
            try {
                ls1Var.f5914e.execute(ls1Var);
            } catch (RejectedExecutionException e2) {
                ls1Var.f.l(e2);
            }
        }
    }

    @Override // c.d.b.a.e.a.ur1
    public final void i() {
        ls1<?> ls1Var = this.q;
        if (ls1Var != null) {
            ls1Var.e();
        }
    }
}
