package b.a0.y.r;

import androidx.work.impl.WorkDatabase;
import b.a0.y.s.p;
import b.a0.y.s.r;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WorkDatabase f553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f555d;

    public b(c cVar, WorkDatabase workDatabase, String str) {
        this.f555d = cVar;
        this.f553b = workDatabase;
        this.f554c = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVarI = ((r) this.f553b.q()).i(this.f554c);
        if (pVarI == null || !pVarI.b()) {
            return;
        }
        synchronized (this.f555d.f559e) {
            this.f555d.h.put(this.f554c, pVarI);
            this.f555d.i.add(pVarI);
            c cVar = this.f555d;
            cVar.j.b(cVar.i);
        }
    }
}
