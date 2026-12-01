package c.d.b.a.e.a;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class xr1<I, O> extends yr1<I, O, tp1<? super I, ? extends O>, O> {
    public xr1(ct1<? extends I> ct1Var, tp1<? super I, ? extends O> tp1Var) {
        super(ct1Var, tp1Var);
    }

    @Override // c.d.b.a.e.a.yr1
    public final void y(@NullableDecl O o) {
        k(o);
    }

    @Override // c.d.b.a.e.a.yr1
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object z(Object obj, @NullableDecl Object obj2) {
        return ((tp1) obj).a(obj2);
    }
}
