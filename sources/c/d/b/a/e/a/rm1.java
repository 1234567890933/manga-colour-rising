package c.d.b.a.e.a;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class rm1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f7127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sm1 f7128c;

    public rm1(sm1 sm1Var) {
        this.f7128c = sm1Var;
        this.f7127b = sm1Var.f7320d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7127b.destroy();
    }
}
