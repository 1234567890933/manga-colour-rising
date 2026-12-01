package c.d.b.a.a.v.b;

import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public long f3088b = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3089c = new Object();

    public l0(long j) {
        this.f3087a = j;
    }

    public final boolean a() {
        synchronized (this.f3089c) {
            long jC = c.d.b.a.a.v.u.B.j.c();
            if (this.f3088b + this.f3087a > jC) {
                return false;
            }
            this.f3088b = jC;
            return true;
        }
    }
}
