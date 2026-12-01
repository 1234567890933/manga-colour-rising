package c.d.b.a.e.a;

import java.io.Closeable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class np1 implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dq1<Integer> f6319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dq1<Integer> f6320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public sq f6321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HttpURLConnection f6322e;

    public np1() {
        dq1<Integer> dq1Var = jp1.f5461a;
        dq1<Integer> dq1Var2 = kp1.f5692a;
        this.f6319b = dq1Var;
        this.f6320c = dq1Var2;
        this.f6321d = null;
    }

    public final HttpURLConnection a(sq sqVar, int i) throws IOException {
        dq1<Integer> dq1Var = new dq1() { // from class: c.d.b.a.e.a.lp1
            @Override // c.d.b.a.e.a.dq1
            public final Object zza() {
                return 265;
            }
        };
        this.f6319b = dq1Var;
        this.f6320c = new dq1() { // from class: c.d.b.a.e.a.mp1
            @Override // c.d.b.a.e.a.dq1
            public final Object zza() {
                return -1;
            }
        };
        this.f6321d = sqVar;
        dq1Var.zza().intValue();
        this.f6320c.zza().intValue();
        sq sqVar2 = this.f6321d;
        Objects.requireNonNull(sqVar2);
        String str = sqVar2.f7344a;
        Set<String> set = tq.g;
        en enVar = c.d.b.a.a.v.u.B.o;
        int iIntValue = ((Integer) ct2.j.f.a(w2.s)).intValue();
        URL url = new URL(str);
        int i2 = 0;
        while (true) {
            i2++;
            if (i2 > 20) {
                throw new IOException("Too many redirects (20)");
            }
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
            uRLConnectionOpenConnection.setReadTimeout(iIntValue);
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Invalid protocol.");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            pm pmVar = new pm(null);
            pmVar.a(httpURLConnection, null);
            httpURLConnection.setInstanceFollowRedirects(false);
            int responseCode = httpURLConnection.getResponseCode();
            pmVar.b(httpURLConnection, responseCode);
            if (responseCode / 100 != 3) {
                this.f6322e = httpURLConnection;
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            if (headerField == null) {
                throw new IOException("Missing Location header in redirect");
            }
            URL url2 = new URL(url, headerField);
            String protocol = url2.getProtocol();
            if (protocol == null) {
                throw new IOException("Protocol is null");
            }
            if (!protocol.equals("http") && !protocol.equals("https")) {
                throw new IOException(protocol.length() != 0 ? "Unsupported scheme: ".concat(protocol) : new String("Unsupported scheme: "));
            }
            b.v.c.h1(headerField.length() != 0 ? "Redirecting to ".concat(headerField) : new String("Redirecting to "));
            httpURLConnection.disconnect();
            url = url2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        HttpURLConnection httpURLConnection = this.f6322e;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
