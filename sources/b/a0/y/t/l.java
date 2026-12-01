package b.a0.y.t;

import androidx.work.impl.WorkDatabase;
import b.a0.t;

/* JADX INFO: loaded from: classes.dex */
public class l implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f628e = b.a0.m.e("StopWorkRunnable");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a0.y.l f629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f631d;

    public l(b.a0.y.l lVar, String str, boolean z) {
        this.f629b = lVar;
        this.f630c = str;
        this.f631d = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zContainsKey;
        boolean zJ;
        b.a0.y.l lVar = this.f629b;
        WorkDatabase workDatabase = lVar.f467c;
        b.a0.y.d dVar = lVar.f;
        b.a0.y.s.q qVarQ = workDatabase.q();
        workDatabase.c();
        try {
            String str = this.f630c;
            synchronized (dVar.l) {
                zContainsKey = dVar.g.containsKey(str);
            }
            if (this.f631d) {
                zJ = this.f629b.f.i(this.f630c);
            } else {
                if (!zContainsKey) {
                    b.a0.y.s.r rVar = (b.a0.y.s.r) qVarQ;
                    if (rVar.f(this.f630c) == t.RUNNING) {
                        rVar.p(t.ENQUEUED, this.f630c);
                    }
                }
                zJ = this.f629b.f.j(this.f630c);
            }
            b.a0.m.c().a(f628e, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f630c, Boolean.valueOf(zJ)), new Throwable[0]);
            workDatabase.k();
            workDatabase.g();
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }
}
