package c.d.b.a.e.a;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes.dex */
public final class gr1<V, X extends Throwable> extends ir1<V, X, is1<? super X, ? extends V>, ct1<? extends V>> {
    public gr1(ct1<? extends V> ct1Var, Class<X> cls, is1<? super X, ? extends V> is1Var) {
        super(ct1Var, cls, is1Var);
    }

    @Override // c.d.b.a.e.a.ir1
    public final /* bridge */ /* synthetic */ void y(Object obj) {
        m((ct1) obj);
    }

    @Override // c.d.b.a.e.a.ir1
    public final /* bridge */ /* synthetic */ Object z(Object obj, Throwable th) {
        is1 is1Var = (is1) obj;
        ct1 ct1VarA = is1Var.a(th);
        wh1.O0(ct1VarA, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", is1Var);
        return ct1VarA;
    }
}
