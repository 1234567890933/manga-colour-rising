package c.d.b.a.e.a;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class nr1 extends jr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater<tr1, Thread> f6339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater<tr1, tr1> f6340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater<ur1, tr1> f6341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater<ur1, mr1> f6342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater<ur1, Object> f6343e;

    public nr1(AtomicReferenceFieldUpdater<tr1, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<tr1, tr1> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<ur1, tr1> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<ur1, mr1> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<ur1, Object> atomicReferenceFieldUpdater5) {
        this.f6339a = atomicReferenceFieldUpdater;
        this.f6340b = atomicReferenceFieldUpdater2;
        this.f6341c = atomicReferenceFieldUpdater3;
        this.f6342d = atomicReferenceFieldUpdater4;
        this.f6343e = atomicReferenceFieldUpdater5;
    }

    @Override // c.d.b.a.e.a.jr1
    public final void a(tr1 tr1Var, Thread thread) {
        this.f6339a.lazySet(tr1Var, thread);
    }

    @Override // c.d.b.a.e.a.jr1
    public final void b(tr1 tr1Var, tr1 tr1Var2) {
        this.f6340b.lazySet(tr1Var, tr1Var2);
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean c(ur1<?> ur1Var, tr1 tr1Var, tr1 tr1Var2) {
        return this.f6341c.compareAndSet(ur1Var, tr1Var, tr1Var2);
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean d(ur1<?> ur1Var, mr1 mr1Var, mr1 mr1Var2) {
        return this.f6342d.compareAndSet(ur1Var, mr1Var, mr1Var2);
    }

    @Override // c.d.b.a.e.a.jr1
    public final boolean e(ur1<?> ur1Var, Object obj, Object obj2) {
        return this.f6343e.compareAndSet(ur1Var, obj, obj2);
    }
}
