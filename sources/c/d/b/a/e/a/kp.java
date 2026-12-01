package c.d.b.a.e.a;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.URL;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class kp implements rj2 {
    public static final Pattern q = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final AtomicReference<byte[]> r = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qj2 f5686e;
    public final vj2<? super kp> f;
    public lj2 g;
    public HttpURLConnection h;
    public InputStream i;
    public boolean j;
    public long k;
    public long l;
    public long m;
    public long n;
    public int o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SSLSocketFactory f5682a = new jp(this);
    public final Set<Socket> p = new HashSet();

    public kp(String str, vj2<? super kp> vj2Var, int i, int i2, int i3) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f5685d = str;
        this.f = vj2Var;
        this.f5686e = new qj2();
        this.f5683b = i;
        this.f5684c = i2;
        this.o = i3;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    @Override // c.d.b.a.e.a.jj2
    public final long a(lj2 lj2Var) throws oj2 {
        long j;
        long jMax;
        this.g = lj2Var;
        long j2 = 0;
        this.n = 0L;
        this.m = 0L;
        try {
            URL url = new URL(lj2Var.f5870a.toString());
            long j3 = lj2Var.f5872c;
            long j4 = lj2Var.f5873d;
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i > 20) {
                    StringBuilder sb = new StringBuilder(31);
                    sb.append("Too many redirects: ");
                    sb.append(i2);
                    throw new NoRouteToHostException(sb.toString());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.f5682a);
                }
                httpURLConnection.setConnectTimeout(this.f5683b);
                httpURLConnection.setReadTimeout(this.f5684c);
                for (Map.Entry<String, String> entry : this.f5686e.a().entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                if (j3 == j2 && j4 == -1) {
                    j3 = j3;
                } else {
                    StringBuilder sb2 = new StringBuilder(27);
                    sb2.append("bytes=");
                    sb2.append(j3);
                    sb2.append("-");
                    String string = sb2.toString();
                    if (j4 != -1) {
                        String strValueOf = String.valueOf(string);
                        StringBuilder sb3 = new StringBuilder(strValueOf.length() + 20);
                        sb3.append(strValueOf);
                        sb3.append((j3 + j4) - 1);
                        string = sb3.toString();
                    }
                    httpURLConnection.setRequestProperty("Range", string);
                }
                httpURLConnection.setRequestProperty("User-Agent", this.f5685d);
                httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                    this.h = httpURLConnection;
                    try {
                        int responseCode2 = httpURLConnection.getResponseCode();
                        if (responseCode2 < 200 || responseCode2 > 299) {
                            Map<String, List<String>> headerFields = this.h.getHeaderFields();
                            f();
                            pj2 pj2Var = new pj2(responseCode2, headerFields, lj2Var);
                            if (responseCode2 != 416) {
                                throw pj2Var;
                            }
                            pj2Var.initCause(new kj2());
                            throw pj2Var;
                        }
                        if (responseCode2 == 200) {
                            j = lj2Var.f5872c;
                            if (j == 0) {
                                j = 0;
                            }
                        } else {
                            j = 0;
                        }
                        this.k = j;
                        long j5 = lj2Var.f5873d;
                        if (j5 == -1) {
                            HttpURLConnection httpURLConnection2 = this.h;
                            String headerField = httpURLConnection2.getHeaderField("Content-Length");
                            if (TextUtils.isEmpty(headerField)) {
                                jMax = -1;
                            } else {
                                try {
                                    jMax = Long.parseLong(headerField);
                                } catch (NumberFormatException unused) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(headerField).length() + 28);
                                    sb4.append("Unexpected Content-Length [");
                                    sb4.append(headerField);
                                    sb4.append("]");
                                    b.v.c.n1(sb4.toString());
                                    jMax = -1;
                                }
                            }
                            String headerField2 = httpURLConnection2.getHeaderField("Content-Range");
                            if (!TextUtils.isEmpty(headerField2)) {
                                Matcher matcher = q.matcher(headerField2);
                                if (matcher.find()) {
                                    try {
                                        long j6 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                                        if (jMax < 0) {
                                            jMax = j6;
                                        } else if (jMax != j6) {
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(headerField).length() + 26 + String.valueOf(headerField2).length());
                                            sb5.append("Inconsistent headers [");
                                            sb5.append(headerField);
                                            sb5.append("] [");
                                            sb5.append(headerField2);
                                            sb5.append("]");
                                            b.v.c.t1(sb5.toString());
                                            jMax = Math.max(jMax, j6);
                                        }
                                    } catch (NumberFormatException unused2) {
                                        StringBuilder sb6 = new StringBuilder(String.valueOf(headerField2).length() + 27);
                                        sb6.append("Unexpected Content-Range [");
                                        sb6.append(headerField2);
                                        sb6.append("]");
                                        b.v.c.n1(sb6.toString());
                                    }
                                }
                            }
                            j5 = jMax != -1 ? jMax - this.k : -1L;
                        }
                        this.l = j5;
                        try {
                            this.i = this.h.getInputStream();
                            this.j = true;
                            vj2<? super kp> vj2Var = this.f;
                            if (vj2Var != null) {
                                ((yp) vj2Var).e(this, lj2Var);
                            }
                            return this.l;
                        } catch (IOException e2) {
                            f();
                            throw new oj2(e2, lj2Var);
                        }
                    } catch (IOException e3) {
                        f();
                        String strValueOf2 = String.valueOf(lj2Var.f5870a.toString());
                        throw new oj2(strValueOf2.length() != 0 ? "Unable to connect to ".concat(strValueOf2) : new String("Unable to connect to "), e3, lj2Var);
                    }
                }
                String headerField3 = httpURLConnection.getHeaderField("Location");
                httpURLConnection.disconnect();
                if (headerField3 == null) {
                    throw new ProtocolException("Null location redirect");
                }
                URL url2 = new URL(url, headerField3);
                String protocol = url2.getProtocol();
                if (!"https".equals(protocol) && !"http".equals(protocol)) {
                    String strValueOf3 = String.valueOf(protocol);
                    throw new ProtocolException(strValueOf3.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf3) : new String("Unsupported protocol redirect: "));
                }
                url = url2;
                i = i2;
                j2 = 0;
                j3 = j3;
            }
        } catch (IOException e4) {
            String strValueOf4 = String.valueOf(lj2Var.f5870a.toString());
            throw new oj2(strValueOf4.length() != 0 ? "Unable to connect to ".concat(strValueOf4) : new String("Unable to connect to "), e4, lj2Var);
        }
    }

    @Override // c.d.b.a.e.a.jj2
    public final Uri b() {
        HttpURLConnection httpURLConnection = this.h;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // c.d.b.a.e.a.rj2
    public final Map<String, List<String>> c() {
        HttpURLConnection httpURLConnection = this.h;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: IOException -> 0x009a, TryCatch #0 {IOException -> 0x009a, blocks: (B:2:0x0000, B:23:0x005c, B:25:0x0064, B:28:0x006f, B:29:0x0075, B:31:0x007d, B:34:0x0084, B:35:0x0089, B:36:0x008a, B:38:0x0094, B:5:0x000b, B:7:0x0016, B:8:0x001a, B:10:0x0022, B:13:0x0038, B:15:0x0042, B:16:0x0048, B:17:0x004d, B:18:0x004e, B:19:0x0053, B:20:0x0054), top: B:43:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084 A[Catch: IOException -> 0x009a, TryCatch #0 {IOException -> 0x009a, blocks: (B:2:0x0000, B:23:0x005c, B:25:0x0064, B:28:0x006f, B:29:0x0075, B:31:0x007d, B:34:0x0084, B:35:0x0089, B:36:0x008a, B:38:0x0094, B:5:0x000b, B:7:0x0016, B:8:0x001a, B:10:0x0022, B:13:0x0038, B:15:0x0042, B:16:0x0048, B:17:0x004d, B:18:0x004e, B:19:0x0053, B:20:0x0054), top: B:43:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008a A[Catch: IOException -> 0x009a, TryCatch #0 {IOException -> 0x009a, blocks: (B:2:0x0000, B:23:0x005c, B:25:0x0064, B:28:0x006f, B:29:0x0075, B:31:0x007d, B:34:0x0084, B:35:0x0089, B:36:0x008a, B:38:0x0094, B:5:0x000b, B:7:0x0016, B:8:0x001a, B:10:0x0022, B:13:0x0038, B:15:0x0042, B:16:0x0048, B:17:0x004d, B:18:0x004e, B:19:0x0053, B:20:0x0054), top: B:43:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0094 A[Catch: IOException -> 0x009a, TRY_LEAVE, TryCatch #0 {IOException -> 0x009a, blocks: (B:2:0x0000, B:23:0x005c, B:25:0x0064, B:28:0x006f, B:29:0x0075, B:31:0x007d, B:34:0x0084, B:35:0x0089, B:36:0x008a, B:38:0x0094, B:5:0x000b, B:7:0x0016, B:8:0x001a, B:10:0x0022, B:13:0x0038, B:15:0x0042, B:16:0x0048, B:17:0x004d, B:18:0x004e, B:19:0x0053, B:20:0x0054), top: B:43:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // c.d.b.a.e.a.jj2
    public final int d(byte[] bArr, int i, int i2) throws oj2 {
        int i3;
        vj2<? super kp> vj2Var;
        try {
            if (this.m != this.k) {
                byte[] andSet = r.getAndSet(null);
                if (andSet == null) {
                    andSet = new byte[4096];
                }
                while (true) {
                    long j = this.m;
                    long j2 = this.k;
                    if (j == j2) {
                        r.set(andSet);
                        break;
                    }
                    int i4 = this.i.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (i4 == -1) {
                        throw new EOFException();
                    }
                    this.m += (long) i4;
                    vj2<? super kp> vj2Var2 = this.f;
                    if (vj2Var2 != null) {
                        ((yp) vj2Var2).j(i4);
                    }
                }
            }
            if (i2 == 0) {
                return 0;
            }
            long j3 = this.l;
            if (j3 != -1) {
                long j4 = j3 - this.n;
                if (j4 != 0) {
                    i2 = (int) Math.min(i2, j4);
                    i3 = this.i.read(bArr, i, i2);
                    if (i3 == -1) {
                        this.n += (long) i3;
                        vj2Var = this.f;
                        if (vj2Var != null) {
                            return i3;
                        }
                        ((yp) vj2Var).j(i3);
                        return i3;
                    }
                    if (this.l == -1) {
                        throw new EOFException();
                    }
                }
            } else {
                i3 = this.i.read(bArr, i, i2);
                if (i3 == -1) {
                    this.n += (long) i3;
                    vj2Var = this.f;
                    if (vj2Var != null) {
                        return i3;
                    }
                    ((yp) vj2Var).j(i3);
                    return i3;
                }
                if (this.l == -1) {
                    throw new EOFException();
                }
            }
            return -1;
        } catch (IOException e2) {
            throw new oj2(e2, this.g);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e A[Catch: Exception -> 0x0067, all -> 0x0087, TRY_LEAVE, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0002, B:5:0x0006, B:9:0x0014, B:28:0x0067, B:31:0x006e, B:32:0x0075, B:15:0x001f, B:17:0x0027, B:23:0x0036, B:25:0x0046, B:27:0x004e, B:8:0x0011), top: B:45:0x0002, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    @Override // c.d.b.a.e.a.jj2
    public final void e() {
        String name;
        try {
            if (this.i != null) {
                HttpURLConnection httpURLConnection = this.h;
                long j = this.l;
                if (j != -1) {
                    j -= this.n;
                }
                int i = hk2.f5025a;
                if (i == 19 || i == 20) {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        if (j == -1) {
                            if (inputStream.read() != -1) {
                                name = inputStream.getClass().getName();
                                if (name.equals("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream") || name.equals("com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream")) {
                                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                    declaredMethod.setAccessible(true);
                                    declaredMethod.invoke(inputStream, new Object[0]);
                                }
                            }
                            this.i = null;
                            f();
                            if (this.j) {
                                this.j = false;
                            }
                            this.p.clear();
                            throw th;
                        }
                        if (j > 2048) {
                            name = inputStream.getClass().getName();
                            if (name.equals("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream")) {
                                Method declaredMethod2 = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                declaredMethod2.setAccessible(true);
                                declaredMethod2.invoke(inputStream, new Object[0]);
                            } else {
                                Method declaredMethod3 = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                declaredMethod3.setAccessible(true);
                                declaredMethod3.invoke(inputStream, new Object[0]);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                try {
                    this.i.close();
                } catch (IOException e2) {
                    throw new oj2(e2, this.g);
                }
            }
            this.i = null;
            f();
            if (this.j) {
                this.j = false;
            }
            this.p.clear();
        } catch (Throwable th) {
            this.i = null;
            f();
            if (this.j) {
                this.j = false;
            }
            this.p.clear();
            throw th;
        }
    }

    public final void f() {
        HttpURLConnection httpURLConnection = this.h;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                b.v.c.p1("Unexpected error while disconnecting", e2);
            }
            this.h = null;
        }
    }
}
