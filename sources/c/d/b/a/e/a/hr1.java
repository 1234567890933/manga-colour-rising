package c.d.b.a.e.a;

import java.lang.Throwable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class hr1<V, X extends Throwable> extends ir1<V, X, tp1<? super X, ? extends V>, V> {
    public hr1(ct1<? extends V> ct1Var, Class<X> cls, tp1<? super X, ? extends V> tp1Var) {
        super(ct1Var, cls, tp1Var);
    }

    @Override // c.d.b.a.e.a.ir1
    public final void y(@NullableDecl V v) {
        k(v);
    }

    @Override // c.d.b.a.e.a.ir1
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object z(Object obj, Throwable th) {
        return ((tp1) obj).a(th);
    }
}
