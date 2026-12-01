package c.d.b.a.e.a;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class uh2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOException f7701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ yh2 f7702c;

    public uh2(yh2 yh2Var, IOException iOException) {
        this.f7702c = yh2Var;
        this.f7701b = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zh2 zh2Var = this.f7702c.f;
        IOException iOException = this.f7701b;
        yp ypVar = (yp) zh2Var;
        xp xpVar = ypVar.l;
        if (xpVar != null) {
            if (ypVar.g.k) {
                xpVar.a("onLoadException", iOException);
            } else {
                xpVar.b("onLoadError", iOException);
            }
        }
    }
}
