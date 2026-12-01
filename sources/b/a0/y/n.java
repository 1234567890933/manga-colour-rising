package b.a0.y;

import android.annotation.SuppressLint;
import androidx.work.ListenableWorker;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class n implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b.a0.y.t.s.c f473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f475d;

    public n(o oVar, b.a0.y.t.s.c cVar, String str) {
        this.f475d = oVar;
        this.f473b = cVar;
        this.f474c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    @SuppressLint({"SyntheticAccessor"})
    public void run() {
        try {
            try {
                ListenableWorker.a aVar = (ListenableWorker.a) this.f473b.get();
                if (aVar == null) {
                    b.a0.m.c().b(o.u, String.format("%s returned a null result. Treating it as a failure.", this.f475d.f.f590c), new Throwable[0]);
                } else {
                    b.a0.m.c().a(o.u, String.format("%s returned a %s result.", this.f475d.f.f590c, aVar), new Throwable[0]);
                    this.f475d.i = aVar;
                }
            } catch (InterruptedException e2) {
                e = e2;
                b.a0.m.c().b(o.u, String.format("%s failed because it threw an exception/error", this.f474c), e);
            } catch (CancellationException e3) {
                b.a0.m.c().d(o.u, String.format("%s was cancelled", this.f474c), e3);
            } catch (ExecutionException e4) {
                e = e4;
                b.a0.m.c().b(o.u, String.format("%s failed because it threw an exception/error", this.f474c), e);
            }
            this.f475d.c();
        } catch (Throwable th) {
            this.f475d.c();
            throw th;
        }
    }
}
