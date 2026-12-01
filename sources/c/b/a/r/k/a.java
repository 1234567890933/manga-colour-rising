package c.b.a.r.k;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e<Object> f2897a = new C0076a();

    /* JADX INFO: renamed from: c.b.a.r.k.a$a, reason: collision with other inner class name */
    public class C0076a implements e<Object> {
        @Override // c.b.a.r.k.a.e
        public void a(Object obj) {
        }
    }

    public interface b<T> {
        T a();
    }

    public static final class c<T> implements b.i.i.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f2898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e<T> f2899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b.i.i.c<T> f2900c;

        public c(b.i.i.c<T> cVar, b<T> bVar, e<T> eVar) {
            this.f2900c = cVar;
            this.f2898a = bVar;
            this.f2899b = eVar;
        }

        @Override // b.i.i.c
        public boolean a(T t) {
            if (t instanceof d) {
                ((c.b.a.r.k.d.b) ((d) t).j()).f2901a = true;
            }
            this.f2899b.a(t);
            return this.f2900c.a(t);
        }

        @Override // b.i.i.c
        public T b() {
            T tB = this.f2900c.b();
            if (tB == null) {
                tB = this.f2898a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    StringBuilder sbJ = c.a.a.a.a.j("Created new ");
                    sbJ.append(tB.getClass());
                    Log.v("FactoryPools", sbJ.toString());
                }
            }
            if (tB instanceof d) {
                ((c.b.a.r.k.d.b) ((d) tB).j()).f2901a = false;
            }
            return tB;
        }
    }

    public interface d {
        c.b.a.r.k.d j();
    }

    public interface e<T> {
        void a(T t);
    }

    public static <T extends d> b.i.i.c<T> a(int i, b<T> bVar) {
        return new c(new b.i.i.e(i), bVar, f2897a);
    }
}
