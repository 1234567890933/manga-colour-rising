package b.a0.y.p.a;

import b.a0.m;
import b.a0.y.s.p;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f486c;

    public a(b bVar, p pVar) {
        this.f486c = bVar;
        this.f485b = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m.c().a(b.f487d, String.format("Scheduling work %s", this.f485b.f588a), new Throwable[0]);
        this.f486c.f488a.c(this.f485b);
    }
}
