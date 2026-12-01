package c.d.b.a.e.a;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class sm1 extends pm1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WebView f7320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f7321e = null;
    public final Map<String, wl1> f;

    public sm1(Map map) {
        this.f = map;
    }

    @Override // c.d.b.a.e.a.pm1
    public final void a() {
        WebView webView = new WebView(fm1.f4593b.f4594a);
        this.f7320d = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f6708a = new kn1(this.f7320d);
        WebView webView2 = this.f7320d;
        if (webView2 != null && !TextUtils.isEmpty(null)) {
            webView2.loadUrl("javascript: ".concat("null"));
        }
        Iterator<String> it = this.f.keySet().iterator();
        if (!it.hasNext()) {
            this.f7321e = Long.valueOf(System.nanoTime());
        } else {
            this.f.get(it.next());
            throw null;
        }
    }

    @Override // c.d.b.a.e.a.pm1
    public final void b() {
        this.f6708a.clear();
        new Handler().postDelayed(new rm1(this), Math.max(4000 - (this.f7321e == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f7321e.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f7320d = null;
    }

    @Override // c.d.b.a.e.a.pm1
    public final void d(ql1 ql1Var, ol1 ol1Var) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap(ol1Var.f6503d);
        for (String str : mapUnmodifiableMap.keySet()) {
            tm1.b(jSONObject, str, (wl1) mapUnmodifiableMap.get(str));
        }
        e(ql1Var, ol1Var, jSONObject);
    }
}
