package b.p;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f1888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f1889b = new Handler();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f1890c;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h f1891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d.a f1892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1893d = false;

        public a(h hVar, d.a aVar) {
            this.f1891b = hVar;
            this.f1892c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1893d) {
                return;
            }
            this.f1891b.d(this.f1892c);
            this.f1893d = true;
        }
    }

    public q(g gVar) {
        this.f1888a = new h(gVar);
    }

    public final void a(d.a aVar) {
        a aVar2 = this.f1890c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f1888a, aVar);
        this.f1890c = aVar3;
        this.f1889b.postAtFrontOfQueue(aVar3);
    }
}
