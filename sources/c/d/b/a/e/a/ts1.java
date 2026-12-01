package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public class ts1<V> extends ss1 implements ct1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ct1<V> f7565b;

    public ts1(ct1<V> ct1Var) {
        Objects.requireNonNull(ct1Var);
        this.f7565b = ct1Var;
    }

    @Override // c.d.b.a.e.a.ct1
    public final void d(Runnable runnable, Executor executor) {
        this.f7565b.d(runnable, executor);
    }
}
