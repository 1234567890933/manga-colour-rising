package b.a0.y.t;

import b.a0.t;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class p implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UUID f649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a0.f f650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b.a0.y.t.s.c f651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f652e;

    public p(q qVar, UUID uuid, b.a0.f fVar, b.a0.y.t.s.c cVar) {
        this.f652e = qVar;
        this.f649b = uuid;
        this.f650c = fVar;
        this.f651d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string = this.f649b.toString();
        b.a0.m mVarC = b.a0.m.c();
        String str = q.f653c;
        mVarC.a(str, String.format("Updating progress for %s (%s)", this.f649b, this.f650c), new Throwable[0]);
        this.f652e.f654a.c();
        try {
            b.a0.y.s.p pVarI = ((b.a0.y.s.r) this.f652e.f654a.q()).i(string);
            if (pVarI == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (pVarI.f589b == t.RUNNING) {
                b.a0.y.s.m mVar = new b.a0.y.s.m(string, this.f650c);
                b.a0.y.s.o oVar = (b.a0.y.s.o) this.f652e.f654a.p();
                oVar.f584a.b();
                oVar.f584a.c();
                try {
                    oVar.f585b.e(mVar);
                    oVar.f584a.k();
                    oVar.f584a.g();
                } catch (Throwable th) {
                    oVar.f584a.g();
                    throw th;
                }
            } else {
                b.a0.m.c().f(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", string), new Throwable[0]);
            }
            this.f651d.k(null);
            this.f652e.f654a.k();
        } catch (Throwable th2) {
            try {
                b.a0.m.c().b(q.f653c, "Error updating Worker progress", th2);
                this.f651d.l(th2);
            } finally {
                this.f652e.f654a.g();
            }
        }
    }
}
