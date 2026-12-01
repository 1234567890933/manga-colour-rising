package c.d.b.a.e.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class nj2 implements rj2 {
    public static final Pattern n = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final AtomicReference<byte[]> o = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qj2 f6289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vj2<? super nj2> f6290e;
    public lj2 f;
    public HttpURLConnection g;
    public InputStream h;
    public boolean i;
    public long j;
    public long k;
    public long l;
    public long m;

    public nj2(String str, vj2 vj2Var, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f6288c = str;
        this.f6290e = vj2Var;
        this.f6289d = new qj2();
        this.f6286a = i;
        this.f6287b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    @Override // c.d.b.a.e.a.jj2
    public final long a(lj2 lj2Var) throws oj2 {
        long j;
        long jMax;
        this.f = lj2Var;
        long j2 = 0;
        this.m = 0L;
        this.l = 0L;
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
                httpURLConnection.setConnectTimeout(this.f6286a);
                httpURLConnection.setReadTimeout(this.f6287b);
                for (Map.Entry<String, String> entry : this.f6289d.a().entrySet()) {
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
                httpURLConnection.setRequestProperty("User-Agent", this.f6288c);
                httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                    this.g = httpURLConnection;
                    try {
                        int responseCode2 = httpURLConnection.getResponseCode();
                        if (responseCode2 < 200 || responseCode2 > 299) {
                            Map<String, List<String>> headerFields = this.g.getHeaderFields();
                            f();
                            pj2 pj2Var = new pj2(responseCode2, headerFields, lj2Var);
                            if (responseCode2 != 416) {
                                throw pj2Var;
                            }
                            pj2Var.initCause(new kj2());
                            throw pj2Var;
                        }
                        this.g.getContentType();
                        if (responseCode2 == 200) {
                            j = lj2Var.f5872c;
                            if (j == 0) {
                                j = 0;
                            }
                        } else {
                            j = 0;
                        }
                        this.j = j;
                        long j5 = lj2Var.f5873d;
                        if (j5 == -1) {
                            HttpURLConnection httpURLConnection2 = this.g;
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
                                    Log.e("DefaultHttpDataSource", sb4.toString());
                                    jMax = -1;
                                }
                            }
                            String headerField2 = httpURLConnection2.getHeaderField("Content-Range");
                            if (!TextUtils.isEmpty(headerField2)) {
                                Matcher matcher = n.matcher(headerField2);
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
                                            Log.w("DefaultHttpDataSource", sb5.toString());
                                            jMax = Math.max(jMax, j6);
                                        }
                                    } catch (NumberFormatException unused2) {
                                        StringBuilder sb6 = new StringBuilder(String.valueOf(headerField2).length() + 27);
                                        sb6.append("Unexpected Content-Range [");
                                        sb6.append(headerField2);
                                        sb6.append("]");
                                        Log.e("DefaultHttpDataSource", sb6.toString());
                                    }
                                }
                            }
                            j5 = jMax != -1 ? jMax - this.j : -1L;
                        }
                        this.k = j5;
                        try {
                            this.h = this.g.getInputStream();
                            this.i = true;
                            vj2<? super nj2> vj2Var = this.f6290e;
                            if (vj2Var != null) {
                                vj2Var.e(this, lj2Var);
                            }
                            return this.k;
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
        HttpURLConnection httpURLConnection = this.g;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // c.d.b.a.e.a.rj2
    public final Map<String, List<String>> c() {
        HttpURLConnection httpURLConnection = this.g;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: IOException -> 0x0096, TryCatch #0 {IOException -> 0x0096, blocks: (B:2:0x0000, B:23:0x005a, B:25:0x0062, B:28:0x006d, B:29:0x0073, B:31:0x007b, B:34:0x0082, B:35:0x0087, B:36:0x0088, B:38:0x0092, B:5:0x000b, B:7:0x0016, B:8:0x001a, B:10:0x0022, B:13:0x0038, B:15:0x0042, B:16:0x0046, B:17:0x004b, B:18:0x004c, B:19:0x0051, B:20:0x0052), top: B:43:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: IOException -> 0x0096, TryCatch #0 {IOException -> 0x0096, blocks: (B:2:0x0000, B:23:0x005a, B:25:0x0062, B:28:0x006d, B:29:0x0073, B:31:0x007b, B:34:0x0082, B:35:0x0087, B:36:0x0088, B:38:0x0092, B:5:0x000b, B:7:0x0016, B:8:0x001a, B:10:0x0022, B:13:0x0038, B:15:0x0042, B:16:0x0046, B:17:0x004b, B:18:0x004c, B:19:0x0051, B:20:0x0052), top: B:43:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[Catch: IOException -> 0x0096, TryCatch #0 {IOException -> 0x0096, blocks: (B:2:0x0000, B:23:0x005a, B:25:0x0062, B:28:0x006d, B:29:0x0073, B:31:0x007b, B:34:0x0082, B:35:0x0087, B:36:0x0088, B:38:0x0092, B:5:0x000b, B:7:0x0016, B:8:0x001a, B:10:0x0022, B:13:0x0038, B:15:0x0042, B:16:0x0046, B:17:0x004b, B:18:0x004c, B:19:0x0051, B:20:0x0052), top: B:43:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0092 A[Catch: IOException -> 0x0096, TRY_LEAVE, TryCatch #0 {IOException -> 0x0096, blocks: (B:2:0x0000, B:23:0x005a, B:25:0x0062, B:28:0x006d, B:29:0x0073, B:31:0x007b, B:34:0x0082, B:35:0x0087, B:36:0x0088, B:38:0x0092, B:5:0x000b, B:7:0x0016, B:8:0x001a, B:10:0x0022, B:13:0x0038, B:15:0x0042, B:16:0x0046, B:17:0x004b, B:18:0x004c, B:19:0x0051, B:20:0x0052), top: B:43:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // c.d.b.a.e.a.jj2
    public final int d(byte[] bArr, int i, int i2) throws oj2 {
        int i3;
        vj2<? super nj2> vj2Var;
        try {
            if (this.l != this.j) {
                byte[] andSet = o.getAndSet(null);
                if (andSet == null) {
                    andSet = new byte[4096];
                }
                while (true) {
                    long j = this.l;
                    long j2 = this.j;
                    if (j == j2) {
                        o.set(andSet);
                        break;
                    }
                    int i4 = this.h.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (i4 == -1) {
                        throw new EOFException();
                    }
                    this.l += (long) i4;
                    vj2<? super nj2> vj2Var2 = this.f6290e;
                    if (vj2Var2 != null) {
                        vj2Var2.h(this, i4);
                    }
                }
            }
            if (i2 == 0) {
                return 0;
            }
            long j3 = this.k;
            if (j3 != -1) {
                long j4 = j3 - this.m;
                if (j4 != 0) {
                    i2 = (int) Math.min(i2, j4);
                    i3 = this.h.read(bArr, i, i2);
                    if (i3 == -1) {
                        this.m += (long) i3;
                        vj2Var = this.f6290e;
                        if (vj2Var != null) {
                            return i3;
                        }
                        vj2Var.h(this, i3);
                        return i3;
                    }
                    if (this.k == -1) {
                        throw new EOFException();
                    }
                }
            } else {
                i3 = this.h.read(bArr, i, i2);
                if (i3 == -1) {
                    this.m += (long) i3;
                    vj2Var = this.f6290e;
                    if (vj2Var != null) {
                        return i3;
                    }
                    vj2Var.h(this, i3);
                    return i3;
                }
                if (this.k == -1) {
                    throw new EOFException();
                }
            }
            return -1;
        } catch (IOException e2) {
            throw new oj2(e2, this.f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e A[Catch: Exception -> 0x0067, all -> 0x0082, TRY_LEAVE, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x0002, B:5:0x0006, B:9:0x0014, B:28:0x0067, B:31:0x006e, B:32:0x0075, B:15:0x001f, B:17:0x0027, B:23:0x0036, B:25:0x0046, B:27:0x004e, B:8:0x0011), top: B:43:0x0002, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    @Override // c.d.b.a.e.a.jj2
    public final void e() {
        String name;
        try {
            if (this.h != null) {
                HttpURLConnection httpURLConnection = this.g;
                long j = this.k;
                if (j != -1) {
                    j -= this.m;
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
                            this.h = null;
                            f();
                            if (this.i) {
                                this.i = false;
                            }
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
                    this.h.close();
                } catch (IOException e2) {
                    throw new oj2(e2, this.f);
                }
            }
            this.h = null;
            f();
            if (this.i) {
                this.i = false;
            }
        } catch (Throwable th) {
            this.h = null;
            f();
            if (this.i) {
                this.i = false;
            }
            throw th;
        }
    }

    public final void f() {
        HttpURLConnection httpURLConnection = this.g;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e2);
            }
            this.g = null;
        }
    }
}
