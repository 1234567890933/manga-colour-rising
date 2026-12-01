package c.d.b.a.e.a;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class wr1<I, O> extends yr1<I, O, is1<? super I, ? extends O>, ct1<? extends O>> {
    public wr1(ct1<? extends I> ct1Var, is1<? super I, ? extends O> is1Var) {
        super(ct1Var, is1Var);
    }

    @Override // c.d.b.a.e.a.yr1
    public final /* bridge */ /* synthetic */ void y(Object obj) {
        m((ct1) obj);
    }

    @Override // c.d.b.a.e.a.yr1
    public final /* bridge */ /* synthetic */ Object z(Object obj, @NullableDecl Object obj2) {
        is1 is1Var = (is1) obj;
        ct1<O> ct1VarA = is1Var.a(obj2);
        wh1.O0(ct1VarA, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", is1Var);
        return ct1VarA;
    }
}
