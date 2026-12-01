package b.a0.y.t;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;

/* JADX INFO: loaded from: classes.dex */
public class n implements Runnable {
    public static final String h = b.a0.m.e("WorkForegroundRunnable");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a0.y.t.s.c<Void> f634b = new b.a0.y.t.s.c<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.a0.y.s.p f636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ListenableWorker f637e;
    public final b.a0.i f;
    public final b.a0.y.t.t.a g;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b.a0.y.t.s.c f638b;

        public a(b.a0.y.t.s.c cVar) {
            this.f638b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f638b.m(n.this.f637e.getForegroundInfoAsync());
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b.a0.y.t.s.c f640b;

        public b(b.a0.y.t.s.c cVar) {
            this.f640b = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                b.a0.h hVar = (b.a0.h) this.f640b.get();
                if (hVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", n.this.f636d.f590c));
                }
                b.a0.m.c().a(n.h, String.format("Updating notification for %s", n.this.f636d.f590c), new Throwable[0]);
                n.this.f637e.setRunInForeground(true);
                n nVar = n.this;
                nVar.f634b.m(((o) nVar.f).a(nVar.f635c, nVar.f637e.getId(), hVar));
            } catch (Throwable th) {
                n.this.f634b.l(th);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public n(Context context, b.a0.y.s.p pVar, ListenableWorker listenableWorker, b.a0.i iVar, b.a0.y.t.t.a aVar) {
        this.f635c = context;
        this.f636d = pVar;
        this.f637e = listenableWorker;
        this.f = iVar;
        this.g = aVar;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.f636d.q || b.i.b.e.A()) {
            this.f634b.k(null);
            return;
        }
        b.a0.y.t.s.c cVar = new b.a0.y.t.s.c();
        ((b.a0.y.t.t.b) this.g).f692c.execute(new a(cVar));
        cVar.b(new b(cVar), ((b.a0.y.t.t.b) this.g).f692c);
    }
}
