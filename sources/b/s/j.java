package b.s;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f2058a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f2059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile b.u.a.f.f f2060c;

    public j(f fVar) {
        this.f2059b = fVar;
    }

    public b.u.a.f.f a() {
        this.f2059b.a();
        if (!this.f2058a.compareAndSet(false, true)) {
            return this.f2059b.d(b());
        }
        if (this.f2060c == null) {
            this.f2060c = this.f2059b.d(b());
        }
        return this.f2060c;
    }

    public abstract String b();

    public void c(b.u.a.f.f fVar) {
        if (fVar == this.f2060c) {
            this.f2058a.set(false);
        }
    }
}
