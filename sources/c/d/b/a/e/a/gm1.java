package c.d.b.a.e.a;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class gm1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebView f4809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4810c;

    public gm1(WebView webView, String str) {
        this.f4809b = webView;
        this.f4810c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4809b.loadUrl(this.f4810c);
    }
}
