package c.d.b.a.a.v;

import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.WebView;
import c.a.a.a.a;
import c.d.b.a.e.a.ga2;
import c.d.b.a.e.a.ha2;
import c.d.b.a.e.a.x3;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AsyncTask<Void, Void, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f3172a;

    public /* synthetic */ r(t tVar) {
        this.f3172a = tVar;
    }

    @Override // android.os.AsyncTask
    public final String doInBackground(Void[] voidArr) {
        try {
            t tVar = this.f3172a;
            tVar.i = tVar.f3180d.get(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            b.v.c.w1("", e2);
        }
        t tVar2 = this.f3172a;
        Objects.requireNonNull(tVar2);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https://").appendEncodedPath(x3.f8293d.d());
        builder.appendQueryParameter("query", tVar2.f.f3176d);
        builder.appendQueryParameter("pubId", tVar2.f.f3174b);
        Map<String, String> map = tVar2.f.f3175c;
        for (String str : map.keySet()) {
            builder.appendQueryParameter(str, map.get(str));
        }
        Uri uriBuild = builder.build();
        ga2 ga2Var = tVar2.i;
        if (ga2Var != null) {
            try {
                uriBuild = ga2Var.c(uriBuild, ga2Var.f4733b.c(tVar2.f3181e));
            } catch (ha2 e3) {
                b.v.c.w1("Unable to process ad data", e3);
            }
        }
        String strE3 = tVar2.E3();
        String encodedQuery = uriBuild.getEncodedQuery();
        return a.g(new StringBuilder(String.valueOf(strE3).length() + 1 + String.valueOf(encodedQuery).length()), strE3, "#", encodedQuery);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(String str) {
        String str2 = str;
        WebView webView = this.f3172a.g;
        if (webView == null || str2 == null) {
            return;
        }
        webView.loadUrl(str2);
    }
}
