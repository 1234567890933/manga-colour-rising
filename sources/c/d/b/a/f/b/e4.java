package c.d.b.a.f.b;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e4 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final URL f9370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f9371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b4 f9372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9373e;
    public final Map<String, String> f;
    public final /* synthetic */ z3 g;

    public e4(z3 z3Var, String str, URL url, byte[] bArr, Map<String, String> map, b4 b4Var) {
        this.g = z3Var;
        b.v.c.f(str);
        this.f9370b = url;
        this.f9371c = bArr;
        this.f9372d = b4Var;
        this.f9373e = str;
        this.f = map;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnectionS;
        Map<String, List<String>> map;
        Map<String, List<String>> map2;
        int i;
        Throwable th;
        int i2;
        IOException iOException;
        a4 a4Var;
        t4 t4VarN;
        int responseCode;
        Map<String, List<String>> headerFields;
        this.g.a();
        OutputStream outputStream = null;
        try {
            httpURLConnectionS = this.g.s(this.f9370b);
            try {
                Map<String, String> map3 = this.f;
                if (map3 != null) {
                    for (Map.Entry<String, String> entry : map3.entrySet()) {
                        httpURLConnectionS.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                if (this.f9371c == null) {
                    responseCode = httpURLConnectionS.getResponseCode();
                    headerFields = httpURLConnectionS.getHeaderFields();
                    byte[] bArrT = z3.t(httpURLConnectionS);
                    httpURLConnectionS.disconnect();
                    t4VarN = this.g.n();
                    a4Var = new a4(this.f9373e, this.f9372d, responseCode, null, bArrT, headerFields, null);
                    t4VarN.v(a4Var);
                }
                byte[] bArrT2 = this.g.h().T(this.f9371c);
                this.g.l().n.b("Uploading data. size", Integer.valueOf(bArrT2.length));
                httpURLConnectionS.setDoOutput(true);
                httpURLConnectionS.addRequestProperty("Content-Encoding", "gzip");
                httpURLConnectionS.setFixedLengthStreamingMode(bArrT2.length);
                httpURLConnectionS.connect();
                OutputStream outputStream2 = httpURLConnectionS.getOutputStream();
                try {
                    outputStream2.write(bArrT2);
                    outputStream2.close();
                    responseCode = httpURLConnectionS.getResponseCode();
                    try {
                        headerFields = httpURLConnectionS.getHeaderFields();
                        try {
                            byte[] bArrT3 = z3.t(httpURLConnectionS);
                            httpURLConnectionS.disconnect();
                            t4VarN = this.g.n();
                            a4Var = new a4(this.f9373e, this.f9372d, responseCode, null, bArrT3, headerFields, null);
                        } catch (IOException e2) {
                            e = e2;
                            i2 = responseCode;
                            map2 = headerFields;
                            iOException = e;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e3) {
                                    this.g.l().f.c("Error closing HTTP compressed POST connection output stream. appId", s3.s(this.f9373e), e3);
                                }
                            }
                            if (httpURLConnectionS != null) {
                                httpURLConnectionS.disconnect();
                            }
                            t4VarN = this.g.n();
                            a4Var = new a4(this.f9373e, this.f9372d, i2, iOException, null, map2, null);
                        } catch (Throwable th2) {
                            th = th2;
                            i = responseCode;
                            map = headerFields;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e4) {
                                    this.g.l().f.c("Error closing HTTP compressed POST connection output stream. appId", s3.s(this.f9373e), e4);
                                }
                            }
                            if (httpURLConnectionS != null) {
                                httpURLConnectionS.disconnect();
                            }
                            this.g.n().v(new a4(this.f9373e, this.f9372d, i, null, null, map, null));
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        map2 = null;
                        i2 = responseCode;
                    } catch (Throwable th3) {
                        map = null;
                        th = th3;
                        i = responseCode;
                    }
                } catch (IOException e6) {
                    map2 = null;
                    i2 = 0;
                    iOException = e6;
                    outputStream = outputStream2;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnectionS != null) {
                        httpURLConnectionS.disconnect();
                    }
                    t4VarN = this.g.n();
                    a4Var = new a4(this.f9373e, this.f9372d, i2, iOException, null, map2, null);
                } catch (Throwable th4) {
                    map = null;
                    i = 0;
                    th = th4;
                    outputStream = outputStream2;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnectionS != null) {
                        httpURLConnectionS.disconnect();
                    }
                    this.g.n().v(new a4(this.f9373e, this.f9372d, i, null, null, map, null));
                    throw th;
                }
                t4VarN.v(a4Var);
            } catch (IOException e7) {
                e = e7;
                map2 = null;
                i2 = 0;
                iOException = e;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnectionS != null) {
                    httpURLConnectionS.disconnect();
                }
                t4VarN = this.g.n();
                a4Var = new a4(this.f9373e, this.f9372d, i2, iOException, null, map2, null);
                t4VarN.v(a4Var);
            } catch (Throwable th5) {
                th = th5;
                map = null;
                i = 0;
                th = th;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnectionS != null) {
                    httpURLConnectionS.disconnect();
                }
                this.g.n().v(new a4(this.f9373e, this.f9372d, i, null, null, map, null));
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            httpURLConnectionS = null;
            map2 = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnectionS = null;
            map = null;
        }
        if (outputStream != null) {
            outputStream.close();
        }
        if (httpURLConnectionS != null) {
            httpURLConnectionS.disconnect();
        }
        t4VarN = this.g.n();
        a4Var = new a4(this.f9373e, this.f9372d, i2, iOException, null, map2, null);
        t4VarN.v(a4Var);
    }
}
