package c.d.b.a.e.a;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class ds1 extends cs1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater<gs1, Set<Throwable>> f4170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater<gs1> f4171b;

    public ds1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f4170a = atomicReferenceFieldUpdater;
        this.f4171b = atomicIntegerFieldUpdater;
    }

    @Override // c.d.b.a.e.a.cs1
    public final void a(gs1 gs1Var, Set<Throwable> set, Set<Throwable> set2) {
        this.f4170a.compareAndSet(gs1Var, null, set2);
    }

    @Override // c.d.b.a.e.a.cs1
    public final int b(gs1 gs1Var) {
        return this.f4171b.decrementAndGet(gs1Var);
    }
}
