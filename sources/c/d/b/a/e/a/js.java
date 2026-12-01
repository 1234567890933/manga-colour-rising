package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import c.d.b.a.e.a.ks;
import c.d.b.a.e.a.ps;
import c.d.b.a.e.a.rs;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(17)
public final class js<WebViewT extends ks & ps & rs> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gs f5476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebViewT f5477b;

    public js(WebViewT webviewt, gs gsVar) {
        this.f5476a = gsVar;
        this.f5477b = webviewt;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "Click string is empty, not proceeding.";
        } else {
            ga2 ga2VarD = this.f5477b.D();
            if (ga2VarD == null) {
                str2 = "Signal utils is empty, ignoring.";
            } else {
                b82 b82Var = ga2VarD.f4733b;
                if (b82Var == null) {
                    str2 = "Signals object is empty, ignoring.";
                } else {
                    if (this.f5477b.getContext() != null) {
                        Context context = this.f5477b.getContext();
                        WebViewT webviewt = this.f5477b;
                        return b82Var.b(context, str, (View) webviewt, webviewt.h());
                    }
                    str2 = "Context is null, ignoring.";
                }
            }
        }
        b.v.c.w0(str2);
        return "";
    }

    @JavascriptInterface
    public void notify(final String str) {
        if (TextUtils.isEmpty(str)) {
            b.v.c.t1("URL is empty, ignoring message");
        } else {
            c.d.b.a.a.v.b.g1.i.post(new Runnable(this, str) { // from class: c.d.b.a.e.a.hs

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final js f5068b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f5069c;

                {
                    this.f5068b = this;
                    this.f5069c = str;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    js jsVar = this.f5068b;
                    String str2 = this.f5069c;
                    gs gsVar = jsVar.f5476a;
                    Uri uri = Uri.parse(str2);
                    pr prVar = ((bs) gsVar.f4850a).n;
                    if (prVar == null) {
                        b.v.c.n1("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
                    } else {
                        prVar.a(uri);
                    }
                }
            });
        }
    }
}
