package c.d.b.a.e.a;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class qm1 extends pm1 {
    @SuppressLint({"SetJavaScriptEnabled"})
    public qm1(WebView webView) {
        if (!webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        this.f6708a = new kn1(webView);
    }
}
