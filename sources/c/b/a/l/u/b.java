package c.b.a.l.u;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f2399b;

    public b(a aVar) {
        this.f2399b = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f2399b;
        Objects.requireNonNull(aVar);
        while (true) {
            try {
                aVar.b((a.b) aVar.f2391d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
