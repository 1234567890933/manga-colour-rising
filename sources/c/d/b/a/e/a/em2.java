package c.d.b.a.e.a;

import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class em2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ValueCallback<String> f4370b = new dm2(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ vl2 f4371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f4372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4373e;
    public final /* synthetic */ gm2 f;

    public em2(gm2 gm2Var, vl2 vl2Var, WebView webView, boolean z) {
        this.f = gm2Var;
        this.f4371c = vl2Var;
        this.f4372d = webView;
        this.f4373e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4372d.getSettings().getJavaScriptEnabled()) {
            try {
                this.f4372d.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.f4370b);
            } catch (Throwable unused) {
                ((dm2) this.f4370b).onReceiveValue("");
            }
        }
    }
}
