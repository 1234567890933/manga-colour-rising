package androidx.lifecycle;

import android.util.Log;
import android.view.View;
import b.m.b.c0;
import b.m.b.l;
import b.p.d;
import b.p.e;
import b.p.g;
import b.p.h;
import b.p.n;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f169a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.c.a.b.b<n<? super T>, LiveData<T>.c> f170b = new b.c.a.b.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f171c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f173e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final Runnable j;

    public class LifecycleBoundObserver extends LiveData<T>.c implements e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final g f174e;
        public final /* synthetic */ LiveData f;

        @Override // b.p.e
        public void d(g gVar, d.a aVar) {
            d.b bVar = ((h) this.f174e.a()).f1879b;
            if (bVar == d.b.DESTROYED) {
                this.f.f(this.f176a);
                return;
            }
            d.b bVar2 = null;
            while (bVar2 != bVar) {
                h(j());
                bVar2 = bVar;
                bVar = ((h) this.f174e.a()).f1879b;
            }
        }

        @Override // androidx.lifecycle.LiveData.c
        public void i() {
            h hVar = (h) this.f174e.a();
            hVar.c("removeObserver");
            hVar.f1878a.m(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        public boolean j() {
            return ((h) this.f174e.a()).f1879b.compareTo(d.b.STARTED) >= 0;
        }
    }

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f169a) {
                obj = LiveData.this.f;
                LiveData.this.f = LiveData.k;
            }
            LiveData.this.g(obj);
        }
    }

    public class b extends LiveData<T>.c {
        public b(LiveData liveData, n<? super T> nVar) {
            super(nVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        public boolean j() {
            return true;
        }
    }

    public abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n<? super T> f176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f178c = -1;

        public c(n<? super T> nVar) {
            this.f176a = nVar;
        }

        public void h(boolean z) {
            if (z == this.f177b) {
                return;
            }
            this.f177b = z;
            LiveData liveData = LiveData.this;
            int i = z ? 1 : -1;
            int i2 = liveData.f171c;
            liveData.f171c = i + i2;
            if (!liveData.f172d) {
                liveData.f172d = true;
                while (true) {
                    try {
                        int i3 = liveData.f171c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            liveData.d();
                        } else if (z3) {
                            liveData.e();
                        }
                        i2 = i3;
                    } catch (Throwable th) {
                        liveData.f172d = false;
                        throw th;
                    }
                }
                liveData.f172d = false;
            }
            if (this.f177b) {
                LiveData.this.c(this);
            }
        }

        public void i() {
        }

        public abstract boolean j();
    }

    public LiveData() {
        Object obj = k;
        this.f = obj;
        this.j = new a();
        this.f173e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (!b.c.a.a.a.d().b()) {
            throw new IllegalStateException(c.a.a.a.a.e("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.c cVar) {
        if (cVar.f177b) {
            if (!cVar.j()) {
                cVar.h(false);
                return;
            }
            int i = cVar.f178c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            cVar.f178c = i2;
            n<? super T> nVar = cVar.f176a;
            Object obj = this.f173e;
            l.d dVar = (l.d) nVar;
            Objects.requireNonNull(dVar);
            if (((g) obj) != null) {
                l lVar = l.this;
                if (lVar.b0) {
                    View viewN0 = lVar.n0();
                    if (viewN0.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (l.this.f0 != null) {
                        if (c0.N(3)) {
                            Log.d("FragmentManager", "DialogFragment " + dVar + " setting the content view on " + l.this.f0);
                        }
                        l.this.f0.setContentView(viewN0);
                    }
                }
            }
        }
    }

    public void c(LiveData<T>.c cVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (cVar != null) {
                b(cVar);
                cVar = null;
            } else {
                b.c.a.b.b<n<? super T>, LiveData<T>.c>.d dVarG = this.f170b.g();
                while (dVarG.hasNext()) {
                    b((c) ((Map.Entry) dVarG.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public void d() {
    }

    public void e() {
    }

    public void f(n<? super T> nVar) {
        a("removeObserver");
        LiveData<T>.c cVarM = this.f170b.m(nVar);
        if (cVarM == null) {
            return;
        }
        cVarM.i();
        cVarM.h(false);
    }

    public abstract void g(T t);
}
