package b.a0.y.t;

import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes.dex */
public class k implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.a0.y.l f625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WorkerParameters.a f627d;

    public k(b.a0.y.l lVar, String str, WorkerParameters.a aVar) {
        this.f625b = lVar;
        this.f626c = str;
        this.f627d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f625b.f.g(this.f626c, this.f627d);
    }
}
