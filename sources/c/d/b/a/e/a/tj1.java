package c.d.b.a.e.a;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class tj1<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ct1<?> f7503d = hu0.a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f7504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f7505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uj1<E> f7506c;

    public tj1(dt1 dt1Var, ScheduledExecutorService scheduledExecutorService, uj1<E> uj1Var) {
        this.f7504a = dt1Var;
        this.f7505b = scheduledExecutorService;
        this.f7506c = uj1Var;
    }

    public final <I> sj1<I> a(E e2, ct1<I> ct1Var) {
        return new sj1<>(this, e2, ct1Var, Collections.singletonList(ct1Var), ct1Var);
    }

    public final lj1 b(E e2, ct1<?>... ct1VarArr) {
        return new lj1(this, e2, Arrays.asList(ct1VarArr));
    }
}
