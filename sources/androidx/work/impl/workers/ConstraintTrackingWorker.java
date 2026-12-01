package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import b.a0.m;
import b.a0.y.l;
import b.a0.y.q.c;
import b.a0.y.q.d;
import b.a0.y.s.p;
import b.a0.y.s.r;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {
    public static final String l = m.e("ConstraintTrkngWrkr");
    public WorkerParameters g;
    public final Object h;
    public volatile boolean i;
    public b.a0.y.t.s.c<ListenableWorker.a> j;
    public ListenableWorker k;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            String strB = constraintTrackingWorker.getInputData().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            if (TextUtils.isEmpty(strB)) {
                m.c().b(ConstraintTrackingWorker.l, "No worker to delegate to.", new Throwable[0]);
            } else {
                ListenableWorker listenableWorkerA = constraintTrackingWorker.getWorkerFactory().a(constraintTrackingWorker.getApplicationContext(), strB, constraintTrackingWorker.g);
                constraintTrackingWorker.k = listenableWorkerA;
                if (listenableWorkerA == null) {
                    m.c().a(ConstraintTrackingWorker.l, "No worker to delegate to.", new Throwable[0]);
                } else {
                    p pVarI = ((r) l.b(constraintTrackingWorker.getApplicationContext()).f467c.q()).i(constraintTrackingWorker.getId().toString());
                    if (pVarI != null) {
                        d dVar = new d(constraintTrackingWorker.getApplicationContext(), constraintTrackingWorker.getTaskExecutor(), constraintTrackingWorker);
                        dVar.b(Collections.singletonList(pVarI));
                        if (!dVar.a(constraintTrackingWorker.getId().toString())) {
                            m.c().a(ConstraintTrackingWorker.l, String.format("Constraints not met for delegate %s. Requesting retry.", strB), new Throwable[0]);
                            constraintTrackingWorker.b();
                            return;
                        }
                        m.c().a(ConstraintTrackingWorker.l, String.format("Constraints met for delegate %s", strB), new Throwable[0]);
                        try {
                            c.d.c.a.a.a<ListenableWorker.a> aVarStartWork = constraintTrackingWorker.k.startWork();
                            ((b.a0.y.t.s.a) aVarStartWork).b(new b.a0.y.u.a(constraintTrackingWorker, aVarStartWork), constraintTrackingWorker.getBackgroundExecutor());
                            return;
                        } catch (Throwable th) {
                            m mVarC = m.c();
                            String str = ConstraintTrackingWorker.l;
                            mVarC.a(str, String.format("Delegated worker %s threw exception in startWork.", strB), th);
                            synchronized (constraintTrackingWorker.h) {
                                if (constraintTrackingWorker.i) {
                                    m.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                                    constraintTrackingWorker.b();
                                } else {
                                    constraintTrackingWorker.a();
                                }
                                return;
                            }
                        }
                    }
                }
            }
            constraintTrackingWorker.a();
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.g = workerParameters;
        this.h = new Object();
        this.i = false;
        this.j = new b.a0.y.t.s.c<>();
    }

    public void a() {
        this.j.k(new ListenableWorker.a.C0004a());
    }

    public void b() {
        this.j.k(new ListenableWorker.a.b());
    }

    @Override // b.a0.y.q.c
    public void d(List<String> list) {
        m.c().a(l, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.h) {
            this.i = true;
        }
    }

    @Override // b.a0.y.q.c
    public void e(List<String> list) {
    }

    @Override // androidx.work.ListenableWorker
    public b.a0.y.t.t.a getTaskExecutor() {
        return l.b(getApplicationContext()).f468d;
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.k;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.k;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.k.stop();
    }

    @Override // androidx.work.ListenableWorker
    public c.d.c.a.a.a<ListenableWorker.a> startWork() {
        getBackgroundExecutor().execute(new a());
        return this.j;
    }
}
