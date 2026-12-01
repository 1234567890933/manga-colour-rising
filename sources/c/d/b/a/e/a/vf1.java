package c.d.b.a.e.a;

import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class vf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.b.k.b f7917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7918b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lock")
    public volatile int f7920d = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f7919c = 0;

    public vf1(c.d.b.a.b.k.b bVar) {
        this.f7917a = bVar;
    }

    public final void a() {
        long jA = this.f7917a.a();
        synchronized (this.f7918b) {
            try {
                if (this.f7920d == 3) {
                    if (this.f7919c + ((Long) ct2.j.f.a(w2.w3)).longValue() <= jA) {
                        this.f7920d = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(int i, int i2) {
        a();
        long jA = this.f7917a.a();
        synchronized (this.f7918b) {
            if (this.f7920d != i) {
                return;
            }
            this.f7920d = i2;
            if (this.f7920d == 3) {
                this.f7919c = jA;
            }
        }
    }
}
