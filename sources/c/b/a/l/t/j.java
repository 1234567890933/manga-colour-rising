package c.b.a.l.t;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j implements d<InputStream> {
    public static final b g = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.v.g f2364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HttpURLConnection f2366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InputStream f2367e;
    public volatile boolean f;

    public static class a implements b {
    }

    public interface b {
    }

    public j(c.b.a.l.v.g gVar, int i) {
        this.f2364b = gVar;
        this.f2365c = i;
    }

    @Override // c.b.a.l.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // c.b.a.l.t.d
    public void b() {
        InputStream inputStream = this.f2367e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f2366d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f2366d = null;
    }

    public final InputStream c(URL url, int i, URL url2, Map<String, String> map) throws IOException {
        if (i >= 5) {
            throw new c.b.a.l.e("Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new c.b.a.l.e("In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        this.f2366d = (HttpURLConnection) url.openConnection();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f2366d.addRequestProperty(entry.getKey(), entry.getValue());
        }
        this.f2366d.setConnectTimeout(this.f2365c);
        this.f2366d.setReadTimeout(this.f2365c);
        this.f2366d.setUseCaches(false);
        this.f2366d.setDoInput(true);
        this.f2366d.setInstanceFollowRedirects(false);
        this.f2366d.connect();
        this.f2367e = this.f2366d.getInputStream();
        if (this.f) {
            return null;
        }
        int responseCode = this.f2366d.getResponseCode();
        int i2 = responseCode / 100;
        if (i2 == 2) {
            HttpURLConnection httpURLConnection = this.f2366d;
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f2367e = new c.b.a.r.c(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    StringBuilder sbJ = c.a.a.a.a.j("Got non empty content encoding: ");
                    sbJ.append(httpURLConnection.getContentEncoding());
                    Log.d("HttpUrlFetcher", sbJ.toString());
                }
                this.f2367e = httpURLConnection.getInputStream();
            }
            return this.f2367e;
        }
        if (!(i2 == 3)) {
            if (responseCode == -1) {
                throw new c.b.a.l.e(responseCode);
            }
            throw new c.b.a.l.e(this.f2366d.getResponseMessage(), responseCode);
        }
        String headerField = this.f2366d.getHeaderField("Location");
        if (TextUtils.isEmpty(headerField)) {
            throw new c.b.a.l.e("Received empty or null redirect url");
        }
        URL url3 = new URL(url, headerField);
        b();
        return c(url3, i + 1, url, map);
    }

    @Override // c.b.a.l.t.d
    public void cancel() {
        this.f = true;
    }

    @Override // c.b.a.l.t.d
    public c.b.a.l.a e() {
        return c.b.a.l.a.REMOTE;
    }

    @Override // c.b.a.l.t.d
    public void f(c.b.a.e eVar, d.a<? super InputStream> aVar) {
        StringBuilder sb;
        int i = c.b.a.r.f.f2886b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            aVar.d(c(this.f2364b.d(), 0, null, this.f2364b.f2595b.a()));
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(c.b.a.r.f.a(jElapsedRealtimeNanos));
                String string = sb.toString();
            }
        } catch (IOException e2) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e2);
            }
            aVar.c(e2);
            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
            } else {
                sb = new StringBuilder();
            }
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                StringBuilder sbJ = c.a.a.a.a.j("Finished http url fetcher fetch in ");
                sbJ.append(c.b.a.r.f.a(jElapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sbJ.toString());
            }
        }
    }
}
