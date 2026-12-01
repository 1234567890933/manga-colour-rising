package c.d.b.a.a.v.b;

import android.content.Context;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f3050c;

    public b1(g1 g1Var, Context context) {
        this.f3050c = g1Var;
        this.f3049b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strI;
        synchronized (this.f3050c.f3066d) {
            g1 g1Var = this.f3050c;
            try {
                strI = new WebView(this.f3049b).getSettings().getUserAgentString();
            } catch (Throwable unused) {
                strI = g1.I();
            }
            g1Var.f3067e = strI;
            this.f3050c.f3066d.notifyAll();
        }
    }
}
