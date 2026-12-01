package b.s;

import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public volatile b.u.a.b f2030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f2031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.u.a.c f2032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f2033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2034e;
    public boolean f;

    @Deprecated
    public List<b> g;
    public final ReentrantReadWriteLock h = new ReentrantReadWriteLock();
    public final ThreadLocal<Integer> i = new ThreadLocal<>();

    public static class a<T extends f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f2035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f2037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList<b> f2038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Executor f2039e;
        public Executor f;
        public b.u.a.c.InterfaceC0045c g;
        public boolean h;
        public boolean j;
        public Set<Integer> l;
        public boolean i = true;
        public final d k = new d();

        public a(Context context, Class<T> cls, String str) {
            this.f2037c = context;
            this.f2035a = cls;
            this.f2036b = str;
        }

        public a<T> a(b.s.k.a... aVarArr) {
            if (this.l == null) {
                this.l = new HashSet();
            }
            for (b.s.k.a aVar : aVarArr) {
                this.l.add(Integer.valueOf(aVar.f2061a));
                this.l.add(Integer.valueOf(aVar.f2062b));
            }
            d dVar = this.k;
            Objects.requireNonNull(dVar);
            for (b.s.k.a aVar2 : aVarArr) {
                int i = aVar2.f2061a;
                int i2 = aVar2.f2062b;
                TreeMap<Integer, b.s.k.a> treeMap = dVar.f2044a.get(Integer.valueOf(i));
                if (treeMap == null) {
                    treeMap = new TreeMap<>();
                    dVar.f2044a.put(Integer.valueOf(i), treeMap);
                }
                b.s.k.a aVar3 = treeMap.get(Integer.valueOf(i2));
                if (aVar3 != null) {
                    Log.w("ROOM", "Overriding migration " + aVar3 + " with " + aVar2);
                }
                treeMap.put(Integer.valueOf(i2), aVar2);
            }
            return this;
        }
    }

    public static abstract class b {
        public void a(b.u.a.b bVar) {
        }
    }

    public enum c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap<Integer, TreeMap<Integer, b.s.k.a>> f2044a = new HashMap<>();
    }

    public f() {
        new ConcurrentHashMap();
        this.f2033d = e();
    }

    public void a() {
        if (this.f2034e) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!h() && this.i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public void c() {
        a();
        b.u.a.b bVarE = this.f2032c.e();
        this.f2033d.d(bVarE);
        ((b.u.a.f.a) bVarE).f2103b.beginTransaction();
    }

    public b.u.a.f.f d(String str) {
        a();
        b();
        return new b.u.a.f.f(((b.u.a.f.a) this.f2032c.e()).f2103b.compileStatement(str));
    }

    public abstract e e();

    public abstract b.u.a.c f(b.s.a aVar);

    @Deprecated
    public void g() {
        ((b.u.a.f.a) this.f2032c.e()).f2103b.endTransaction();
        if (h()) {
            return;
        }
        e eVar = this.f2033d;
        if (eVar.f2019e.compareAndSet(false, true)) {
            eVar.f2018d.f2031b.execute(eVar.j);
        }
    }

    public boolean h() {
        return ((b.u.a.f.a) this.f2032c.e()).f2103b.inTransaction();
    }

    public boolean i() {
        b.u.a.b bVar = this.f2030a;
        return bVar != null && ((b.u.a.f.a) bVar).f2103b.isOpen();
    }

    public Cursor j(b.u.a.e eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        if (cancellationSignal == null) {
            return ((b.u.a.f.a) this.f2032c.e()).c(eVar);
        }
        b.u.a.f.a aVar = (b.u.a.f.a) this.f2032c.e();
        return aVar.f2103b.rawQueryWithFactory(new b.u.a.f.b(aVar, eVar), eVar.a(), b.u.a.f.a.f2102c, null, cancellationSignal);
    }

    @Deprecated
    public void k() {
        ((b.u.a.f.a) this.f2032c.e()).f2103b.setTransactionSuccessful();
    }
}
