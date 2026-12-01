package c.b.a.l.u;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class v<Z> implements w<Z>, c.b.a.r.k.a.d {
    public static final b.i.i.c<v<?>> f = c.b.a.r.k.a.a(20, new a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.r.k.d f2563b = new c.b.a.r.k.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w<Z> f2564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2566e;

    public class a implements c.b.a.r.k.a.b<v<?>> {
        @Override // c.b.a.r.k.a.b
        public v<?> a() {
            return new v<>();
        }
    }

    public static <Z> v<Z> a(w<Z> wVar) {
        v<Z> vVar = (v) f.b();
        Objects.requireNonNull(vVar, "Argument must not be null");
        vVar.f2566e = false;
        vVar.f2565d = true;
        vVar.f2564c = wVar;
        return vVar;
    }

    @Override // c.b.a.l.u.w
    public int b() {
        return this.f2564c.b();
    }

    @Override // c.b.a.l.u.w
    public Class<Z> c() {
        return this.f2564c.c();
    }

    @Override // c.b.a.l.u.w
    public synchronized void d() {
        this.f2563b.a();
        this.f2566e = true;
        if (!this.f2565d) {
            this.f2564c.d();
            this.f2564c = null;
            f.a(this);
        }
    }

    public synchronized void e() {
        this.f2563b.a();
        if (!this.f2565d) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f2565d = false;
        if (this.f2566e) {
            d();
        }
    }

    @Override // c.b.a.l.u.w
    public Z get() {
        return this.f2564c.get();
    }

    @Override // c.b.a.r.k.a.d
    public c.b.a.r.k.d j() {
        return this.f2563b;
    }
}
