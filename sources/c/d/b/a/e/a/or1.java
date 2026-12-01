package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class or1<V> implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ur1<V> f6538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct1<? extends V> f6539c;

    public or1(ur1<V> ur1Var, ct1<? extends V> ct1Var) {
        this.f6538b = ur1Var;
        this.f6539c = ct1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((ur1) this.f6538b).f7776b != this) {
            return;
        }
        if (ur1.g.e(this.f6538b, this, ur1.f(this.f6539c))) {
            ur1.v(this.f6538b);
        }
    }
}
