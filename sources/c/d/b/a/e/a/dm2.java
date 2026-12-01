package c.d.b.a.e.a;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class dm2 implements ValueCallback<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ em2 f4146a;

    public dm2(em2 em2Var) {
        this.f4146a = em2Var;
    }

    @Override // android.webkit.ValueCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onReceiveValue(String str) {
        float x;
        float y;
        float width;
        int height;
        em2 em2Var = this.f4146a;
        gm2 gm2Var = em2Var.f;
        vl2 vl2Var = em2Var.f4371c;
        WebView webView = em2Var.f4372d;
        boolean z = em2Var.f4373e;
        Objects.requireNonNull(gm2Var);
        synchronized (vl2Var.g) {
            vl2Var.m--;
        }
        try {
            boolean z2 = true;
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("text");
                if (gm2Var.o || TextUtils.isEmpty(webView.getTitle())) {
                    x = webView.getX();
                    y = webView.getY();
                    width = webView.getWidth();
                    height = webView.getHeight();
                } else {
                    String title = webView.getTitle();
                    StringBuilder sb = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(strOptString).length());
                    sb.append(title);
                    sb.append("\n");
                    sb.append(strOptString);
                    strOptString = sb.toString();
                    x = webView.getX();
                    y = webView.getY();
                    width = webView.getWidth();
                    height = webView.getHeight();
                }
                vl2Var.a(strOptString, z, x, y, width, height);
            }
            synchronized (vl2Var.g) {
                if (vl2Var.m != 0) {
                    z2 = false;
                }
            }
            if (z2) {
                gm2Var.f4814e.a(vl2Var);
            }
        } catch (JSONException unused) {
            b.v.c.h1("Json string may be malformed.");
        } catch (Throwable th) {
            b.v.c.k1("Failed to get webview content.", th);
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(th, "ContentFetchTask.processWebViewContent");
        }
    }
}
