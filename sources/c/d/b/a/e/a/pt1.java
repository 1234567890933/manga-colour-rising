package c.d.b.a.e.a;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes.dex */
public final class pt1<V> extends ps1<V> implements RunnableFuture<V> {
    public volatile bt1<?> i;

    public pt1(hs1<V> hs1Var) {
        this.i = new nt1(this, hs1Var);
    }

    public pt1(Callable<V> callable) {
        this.i = new ot1(this, callable);
    }

    @Override // c.d.b.a.e.a.ur1
    public final String g() {
        bt1<?> bt1Var = this.i;
        if (bt1Var == null) {
            return super.g();
        }
        String strValueOf = String.valueOf(bt1Var);
        return c.a.a.a.a.g(new StringBuilder(strValueOf.length() + 7), "task=[", strValueOf, "]");
    }

    @Override // c.d.b.a.e.a.ur1
    public final void h() {
        bt1<?> bt1Var;
        if (j() && (bt1Var = this.i) != null) {
            bt1Var.e();
        }
        this.i = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        bt1<?> bt1Var = this.i;
        if (bt1Var != null) {
            bt1Var.run();
        }
        this.i = null;
    }
}
