package c.b.a.l.u;

import android.os.SystemClock;
import android.util.Log;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements g, g.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h<?> f2400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g.a f2401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f2403e;
    public Object f;
    public volatile c.b.a.l.v.n.a<?> g;
    public e h;

    public b0(h<?> hVar, g.a aVar) {
        this.f2400b = hVar;
        this.f2401c = aVar;
    }

    @Override // c.b.a.l.u.g
    public boolean a() {
        Object obj = this.f;
        if (obj != null) {
            this.f = null;
            int i = c.b.a.r.f.f2886b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                c.b.a.l.d<X> dVarE = this.f2400b.e(obj);
                f fVar = new f(dVarE, obj, this.f2400b.i);
                c.b.a.l.m mVar = this.g.f2616a;
                h<?> hVar = this.f2400b;
                this.h = new e(mVar, hVar.n);
                hVar.b().a(this.h, fVar);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.h + ", data: " + obj + ", encoder: " + dVarE + ", duration: " + c.b.a.r.f.a(jElapsedRealtimeNanos));
                }
                this.g.f2618c.b();
                this.f2403e = new d(Collections.singletonList(this.g.f2616a), this.f2400b, this);
            } catch (Throwable th) {
                this.g.f2618c.b();
                throw th;
            }
        }
        d dVar = this.f2403e;
        if (dVar != null && dVar.a()) {
            return true;
        }
        this.f2403e = null;
        this.g = null;
        boolean z = false;
        while (!z) {
            if (!(this.f2402d < this.f2400b.c().size())) {
                break;
            }
            List<c.b.a.l.v.n.a<?>> listC = this.f2400b.c();
            int i2 = this.f2402d;
            this.f2402d = i2 + 1;
            this.g = listC.get(i2);
            if (this.g != null && (this.f2400b.p.c(this.g.f2618c.e()) || this.f2400b.g(this.g.f2618c.a()))) {
                this.g.f2618c.f(this.f2400b.o, new a0(this, this.g));
                z = true;
            }
        }
        return z;
    }

    @Override // c.b.a.l.u.g
    public void cancel() {
        c.b.a.l.v.n.a<?> aVar = this.g;
        if (aVar != null) {
            aVar.f2618c.cancel();
        }
    }

    @Override // c.b.a.l.u.g.a
    public void d() {
        throw new UnsupportedOperationException();
    }

    @Override // c.b.a.l.u.g.a
    public void f(c.b.a.l.m mVar, Exception exc, c.b.a.l.t.d<?> dVar, c.b.a.l.a aVar) {
        this.f2401c.f(mVar, exc, dVar, this.g.f2618c.e());
    }

    @Override // c.b.a.l.u.g.a
    public void g(c.b.a.l.m mVar, Object obj, c.b.a.l.t.d<?> dVar, c.b.a.l.a aVar, c.b.a.l.m mVar2) {
        this.f2401c.g(mVar, obj, dVar, this.g.f2618c.e(), mVar);
    }
}
