package c.b.a.l.u;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class q<Z> implements w<Z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w<Z> f2550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f2551e;
    public final c.b.a.l.m f;
    public int g;
    public boolean h;

    public interface a {
        void a(c.b.a.l.m mVar, q<?> qVar);
    }

    public q(w<Z> wVar, boolean z, boolean z2, c.b.a.l.m mVar, a aVar) {
        Objects.requireNonNull(wVar, "Argument must not be null");
        this.f2550d = wVar;
        this.f2548b = z;
        this.f2549c = z2;
        this.f = mVar;
        Objects.requireNonNull(aVar, "Argument must not be null");
        this.f2551e = aVar;
    }

    public synchronized void a() {
        if (this.h) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.g++;
    }

    @Override // c.b.a.l.u.w
    public int b() {
        return this.f2550d.b();
    }

    @Override // c.b.a.l.u.w
    public Class<Z> c() {
        return this.f2550d.c();
    }

    @Override // c.b.a.l.u.w
    public synchronized void d() {
        if (this.g > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.h) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.h = true;
        if (this.f2549c) {
            this.f2550d.d();
        }
    }

    public void e() {
        boolean z;
        synchronized (this) {
            int i = this.g;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.g = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f2551e.a(this.f, this);
        }
    }

    @Override // c.b.a.l.u.w
    public Z get() {
        return this.f2550d.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f2548b + ", listener=" + this.f2551e + ", key=" + this.f + ", acquired=" + this.g + ", isRecycled=" + this.h + ", resource=" + this.f2550d + '}';
    }
}
