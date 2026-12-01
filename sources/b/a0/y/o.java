package b.a0.y;

import android.content.Context;
import android.database.Cursor;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import b.a0.y.s.p;
import b.a0.y.s.q;
import b.a0.y.s.r;
import b.a0.y.s.t;
import b.a0.y.s.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class o implements Runnable {
    public static final String u = b.a0.m.e("WorkerWrapper");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<e> f478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WorkerParameters.a f479e;
    public p f;
    public b.a0.y.t.t.a h;
    public b.a0.c j;
    public b.a0.y.r.a k;
    public WorkDatabase l;
    public q m;
    public b.a0.y.s.b n;
    public t o;
    public List<String> p;
    public String q;
    public volatile boolean t;
    public ListenableWorker.a i = new ListenableWorker.a.C0004a();
    public b.a0.y.t.s.c<Boolean> r = new b.a0.y.t.s.c<>();
    public c.d.c.a.a.a<ListenableWorker.a> s = null;
    public ListenableWorker g = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.a0.y.r.a f481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b.a0.y.t.t.a f482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b.a0.c f483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public WorkDatabase f484e;
        public String f;
        public List<e> g;
        public WorkerParameters.a h = new WorkerParameters.a();

        public a(Context context, b.a0.c cVar, b.a0.y.t.t.a aVar, b.a0.y.r.a aVar2, WorkDatabase workDatabase, String str) {
            this.f480a = context.getApplicationContext();
            this.f482c = aVar;
            this.f481b = aVar2;
            this.f483d = cVar;
            this.f484e = workDatabase;
            this.f = str;
        }
    }

    public o(a aVar) {
        this.f476b = aVar.f480a;
        this.h = aVar.f482c;
        this.k = aVar.f481b;
        this.f477c = aVar.f;
        this.f478d = aVar.g;
        this.f479e = aVar.h;
        this.j = aVar.f483d;
        WorkDatabase workDatabase = aVar.f484e;
        this.l = workDatabase;
        this.m = workDatabase.q();
        this.n = this.l.l();
        this.o = this.l.r();
    }

    public final void a(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            b.a0.m.c().d(u, String.format("Worker result SUCCESS for %s", this.q), new Throwable[0]);
            if (!this.f.c()) {
                this.l.c();
                try {
                    ((r) this.m).p(b.a0.t.SUCCEEDED, this.f477c);
                    ((r) this.m).n(this.f477c, ((ListenableWorker.a.c) this.i).f331a);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (String str : (ArrayList) ((b.a0.y.s.c) this.n).a(this.f477c)) {
                        if (((r) this.m).f(str) == b.a0.t.BLOCKED && ((b.a0.y.s.c) this.n).b(str)) {
                            b.a0.m.c().d(u, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                            ((r) this.m).p(b.a0.t.ENQUEUED, str);
                            ((r) this.m).o(str, jCurrentTimeMillis);
                        }
                    }
                    this.l.k();
                    return;
                } finally {
                    this.l.g();
                    f(false);
                }
            }
        } else if (aVar instanceof ListenableWorker.a.b) {
            b.a0.m.c().d(u, String.format("Worker result RETRY for %s", this.q), new Throwable[0]);
            d();
            return;
        } else {
            b.a0.m.c().d(u, String.format("Worker result FAILURE for %s", this.q), new Throwable[0]);
            if (!this.f.c()) {
                h();
                return;
            }
        }
        e();
    }

    public final void b(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (((r) this.m).f(str2) != b.a0.t.CANCELLED) {
                ((r) this.m).p(b.a0.t.FAILED, str2);
            }
            linkedList.addAll(((b.a0.y.s.c) this.n).a(str2));
        }
    }

    public void c() {
        if (!i()) {
            this.l.c();
            try {
                b.a0.t tVarF = ((r) this.m).f(this.f477c);
                ((b.a0.y.s.o) this.l.p()).a(this.f477c);
                if (tVarF == null) {
                    f(false);
                } else if (tVarF == b.a0.t.RUNNING) {
                    a(this.i);
                } else if (!tVarF.d()) {
                    d();
                }
                this.l.k();
                this.l.g();
            } catch (Throwable th) {
                this.l.g();
                throw th;
            }
        }
        List<e> list = this.f478d;
        if (list != null) {
            Iterator<e> it = list.iterator();
            while (it.hasNext()) {
                it.next().b(this.f477c);
            }
            f.a(this.j, this.l, this.f478d);
        }
    }

    public final void d() {
        this.l.c();
        try {
            ((r) this.m).p(b.a0.t.ENQUEUED, this.f477c);
            ((r) this.m).o(this.f477c, System.currentTimeMillis());
            ((r) this.m).l(this.f477c, -1L);
            this.l.k();
        } finally {
            this.l.g();
            f(true);
        }
    }

    public final void e() {
        this.l.c();
        try {
            ((r) this.m).o(this.f477c, System.currentTimeMillis());
            ((r) this.m).p(b.a0.t.ENQUEUED, this.f477c);
            ((r) this.m).m(this.f477c);
            ((r) this.m).l(this.f477c, -1L);
            this.l.k();
        } finally {
            this.l.g();
            f(false);
        }
    }

    public final void f(boolean z) {
        ListenableWorker listenableWorker;
        this.l.c();
        try {
            r rVar = (r) this.l.q();
            Objects.requireNonNull(rVar);
            b.s.h hVarD = b.s.h.d("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
            rVar.f595a.b();
            Cursor cursorA = b.s.l.b.a(rVar.f595a, hVarD, false, null);
            try {
                boolean z2 = cursorA.moveToFirst() && cursorA.getInt(0) != 0;
                cursorA.close();
                hVarD.i();
                if (!z2) {
                    b.a0.y.t.g.a(this.f476b, RescheduleReceiver.class, false);
                }
                if (z) {
                    ((r) this.m).p(b.a0.t.ENQUEUED, this.f477c);
                    ((r) this.m).l(this.f477c, -1L);
                }
                if (this.f != null && (listenableWorker = this.g) != null && listenableWorker.isRunInForeground()) {
                    b.a0.y.r.a aVar = this.k;
                    String str = this.f477c;
                    d dVar = (d) aVar;
                    synchronized (dVar.l) {
                        dVar.g.remove(str);
                        dVar.h();
                    }
                }
                this.l.k();
                this.l.g();
                this.r.k(Boolean.valueOf(z));
            } catch (Throwable th) {
                cursorA.close();
                hVarD.i();
                throw th;
            }
        } catch (Throwable th2) {
            this.l.g();
            throw th2;
        }
    }

    public final void g() {
        b.a0.t tVarF = ((r) this.m).f(this.f477c);
        if (tVarF == b.a0.t.RUNNING) {
            b.a0.m.c().a(u, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f477c), new Throwable[0]);
            f(true);
        } else {
            b.a0.m.c().a(u, String.format("Status for %s is %s; not doing any work", this.f477c, tVarF), new Throwable[0]);
            f(false);
        }
    }

    public void h() {
        this.l.c();
        try {
            b(this.f477c);
            ((r) this.m).n(this.f477c, ((ListenableWorker.a.C0004a) this.i).f330a);
            this.l.k();
        } finally {
            this.l.g();
            f(false);
        }
    }

    public final boolean i() {
        if (!this.t) {
            return false;
        }
        b.a0.m.c().a(u, String.format("Work interrupted for %s", this.q), new Throwable[0]);
        b.a0.t tVarF = ((r) this.m).f(this.f477c);
        if (tVarF == null) {
            f(false);
        } else {
            f(!tVarF.d());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00be A[Catch: all -> 0x02de, TryCatch #2 {all -> 0x02de, blocks: (B:14:0x0057, B:16:0x005d, B:18:0x0065, B:19:0x007f, B:40:0x00f6, B:20:0x0083, B:22:0x0087, B:23:0x00a9, B:25:0x00af, B:27:0x00b5, B:42:0x0100, B:32:0x00be, B:37:0x00d1, B:39:0x00d9), top: B:108:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
    @Override // java.lang.Runnable
    public void run() {
        p pVar;
        boolean z;
        b.a0.j jVar;
        b.a0.f fVarA;
        boolean z2;
        List<String> listA = ((u) this.o).a(this.f477c);
        this.p = listA;
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f477c);
        sb.append(", tags={ ");
        boolean z3 = true;
        for (String str : listA) {
            if (z3) {
                z3 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        this.q = sb.toString();
        b.a0.t tVar = b.a0.t.ENQUEUED;
        if (i()) {
            return;
        }
        this.l.c();
        try {
            p pVarI = ((r) this.m).i(this.f477c);
            this.f = pVarI;
            if (pVarI != null) {
                if (pVarI.f589b == tVar) {
                    if (pVarI.c()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        pVar = this.f;
                        if (pVar.n == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            b.a0.m.c().a(u, String.format("Delaying execution for %s because it is being executed before schedule.", this.f.f590c), new Throwable[0]);
                            f(true);
                        }
                    } else {
                        p pVar2 = this.f;
                        if (pVar2.f589b == tVar && pVar2.k > 0) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            pVar = this.f;
                            if (pVar.n == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z && jCurrentTimeMillis2 < pVar.a()) {
                                b.a0.m.c().a(u, String.format("Delaying execution for %s because it is being executed before schedule.", this.f.f590c), new Throwable[0]);
                                f(true);
                            }
                        }
                    }
                    this.l.k();
                    this.l.g();
                    if (!this.f.c()) {
                        b.a0.l lVar = this.j.f392d;
                        String str2 = this.f.f591d;
                        Objects.requireNonNull(lVar);
                        String str3 = b.a0.j.f415a;
                        try {
                            jVar = (b.a0.j) Class.forName(str2).newInstance();
                        } catch (Exception e2) {
                            b.a0.m.c().b(b.a0.j.f415a, c.a.a.a.a.d("Trouble instantiating + ", str2), e2);
                            jVar = null;
                        }
                        if (jVar == null) {
                            b.a0.m.c().b(u, String.format("Could not create Input Merger %s", this.f.f591d), new Throwable[0]);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(this.f.f592e);
                            q qVar = this.m;
                            String str4 = this.f477c;
                            r rVar = (r) qVar;
                            Objects.requireNonNull(rVar);
                            b.s.h hVarD = b.s.h.d("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
                            if (str4 == null) {
                                hVarD.g(1);
                            } else {
                                hVarD.h(1, str4);
                            }
                            rVar.f595a.b();
                            Cursor cursorA = b.s.l.b.a(rVar.f595a, hVarD, false, null);
                            try {
                                ArrayList arrayList2 = new ArrayList(cursorA.getCount());
                                while (cursorA.moveToNext()) {
                                    arrayList2.add(b.a0.f.a(cursorA.getBlob(0)));
                                }
                                cursorA.close();
                                hVarD.i();
                                arrayList.addAll(arrayList2);
                                fVarA = jVar.a(arrayList);
                            } catch (Throwable th) {
                                cursorA.close();
                                hVarD.i();
                                throw th;
                            }
                        }
                        h();
                        return;
                    }
                    fVarA = this.f.f592e;
                    b.a0.f fVar = fVarA;
                    UUID uuidFromString = UUID.fromString(this.f477c);
                    List<String> list = this.p;
                    WorkerParameters.a aVar = this.f479e;
                    int i = this.f.k;
                    b.a0.c cVar = this.j;
                    WorkerParameters workerParameters = new WorkerParameters(uuidFromString, fVar, list, aVar, i, cVar.f389a, this.h, cVar.f391c, new b.a0.y.t.q(this.l, this.h), new b.a0.y.t.o(this.l, this.k, this.h));
                    if (this.g == null) {
                        this.g = this.j.f391c.a(this.f476b, this.f.f590c, workerParameters);
                    }
                    ListenableWorker listenableWorker = this.g;
                    if (listenableWorker == null) {
                        b.a0.m.c().b(u, String.format("Could not create Worker %s", this.f.f590c), new Throwable[0]);
                    } else {
                        if (!listenableWorker.isUsed()) {
                            this.g.setUsed();
                            this.l.c();
                            try {
                                if (((r) this.m).f(this.f477c) == tVar) {
                                    z2 = true;
                                    ((r) this.m).p(b.a0.t.RUNNING, this.f477c);
                                    ((r) this.m).k(this.f477c);
                                } else {
                                    z2 = false;
                                }
                                this.l.k();
                                this.l.g();
                                if (!z2) {
                                    g();
                                    return;
                                }
                                if (i()) {
                                    return;
                                }
                                b.a0.y.t.s.c cVar2 = new b.a0.y.t.s.c();
                                b.a0.y.t.n nVar = new b.a0.y.t.n(this.f476b, this.f, this.g, workerParameters.j, this.h);
                                ((b.a0.y.t.t.b) this.h).f692c.execute(nVar);
                                b.a0.y.t.s.c<Void> cVar3 = nVar.f634b;
                                cVar3.b(new m(this, cVar3, cVar2), ((b.a0.y.t.t.b) this.h).f692c);
                                cVar2.b(new n(this, cVar2, this.q), ((b.a0.y.t.t.b) this.h).f690a);
                                return;
                            } catch (Throwable th2) {
                                this.l.g();
                                throw th2;
                            }
                        }
                        b.a0.m.c().b(u, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f.f590c), new Throwable[0]);
                    }
                    h();
                    return;
                }
                g();
                this.l.k();
                b.a0.m.c().a(u, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f.f590c), new Throwable[0]);
                this.l.g();
            }
            b.a0.m.c().b(u, String.format("Didn't find WorkSpec for id %s", this.f477c), new Throwable[0]);
            f(false);
            this.l.k();
            this.l.g();
        } catch (Throwable th3) {
            this.l.g();
            throw th3;
        }
    }
}
