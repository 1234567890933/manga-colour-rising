package c.d.b.a.f.b;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class u4<V> extends FutureTask<V> implements Comparable<u4<V>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t4 f9756e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(t4 t4Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.f9756e = t4Var;
        long andIncrement = t4.k.getAndIncrement();
        this.f9753b = andIncrement;
        this.f9755d = str;
        this.f9754c = z;
        if (andIncrement == Long.MAX_VALUE) {
            t4Var.l().f.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        u4 u4Var = (u4) obj;
        boolean z = this.f9754c;
        if (z != u4Var.f9754c) {
            return z ? -1 : 1;
        }
        long j = this.f9753b;
        long j2 = u4Var.f9753b;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.f9756e.l().g.b("Two tasks share the same index. index", Long.valueOf(this.f9753b));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.f9756e.l().f.b(this.f9755d, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(t4 t4Var, Callable<V> callable, boolean z, String str) {
        super(callable);
        this.f9756e = t4Var;
        long andIncrement = t4.k.getAndIncrement();
        this.f9753b = andIncrement;
        this.f9755d = str;
        this.f9754c = z;
        if (andIncrement == Long.MAX_VALUE) {
            t4Var.l().f.a("Tasks index overflow");
        }
    }
}
