package c.d.b.a.e.a;

import android.os.SystemClock;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class zd implements oo2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pf f8732a = new pf(4096);

    public zd(bd bdVar) {
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:147:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:158:0x0308  */
    /* JADX WARN: Code duplicated, block: B:160:0x0320  */
    /* JADX WARN: Code duplicated, block: B:179:0x0350  */
    /* JADX WARN: Code duplicated, block: B:183:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x035c A[SYNTHETIC] */
    @Override // c.d.b.a.e.a.oo2
    public kr2 a(s0<?> s0Var) throws Throwable {
        jl jlVar;
        byte[] bArr;
        String strValueOf;
        String str;
        int i;
        u8 kq2Var;
        String str2;
        kr2 kr2Var;
        Map mapEmptyMap;
        byte[] byteArray;
        byte[] bArrA;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            boolean z = true;
            try {
                of2 of2Var = s0Var.k;
                if (of2Var == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str3 = of2Var.f6472b;
                    if (str3 != null) {
                        map.put("If-None-Match", str3);
                    }
                    long j = of2Var.f6474d;
                    if (j > 0) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                        map.put("If-Modified-Since", simpleDateFormat.format(new Date(j)));
                    }
                    mapEmptyMap = map;
                }
                String str4 = s0Var.f7185d;
                HashMap map2 = new HashMap();
                map2.putAll(mapEmptyMap);
                map2.putAll(s0Var.l());
                URL url = new URL(str4);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
                int i2 = s0Var.m.f3739a;
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                "https".equals(url.getProtocol());
                try {
                    for (String str5 : map2.keySet()) {
                        httpURLConnection.setRequestProperty(str5, (String) map2.get(str5));
                    }
                    if (s0Var.f7184c != 0) {
                        httpURLConnection.setRequestMethod("POST");
                        byte[] bArrM = s0Var.m();
                        if (bArrM != null) {
                            httpURLConnection.setDoOutput(true);
                            if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                            }
                            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                            dataOutputStream.write(bArrM);
                            dataOutputStream.close();
                        }
                    } else {
                        httpURLConnection.setRequestMethod("GET");
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == -1) {
                        try {
                            throw new IOException("Could not retrieve response code from HttpUrlConnection.");
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (!z) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    }
                    if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                        jlVar = new jl(responseCode, ho.a(httpURLConnection.getHeaderFields()), -1, null);
                        httpURLConnection.disconnect();
                    } else {
                        try {
                            jlVar = new jl(responseCode, ho.a(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new km(httpURLConnection));
                        } catch (Throwable th2) {
                            th = th2;
                            if (!z) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (IOException e2) {
                                    e = e2;
                                    jlVar = null;
                                    bArr = null;
                                    if (e instanceof SocketTimeoutException) {
                                        kq2Var = new u7();
                                        str2 = "socket";
                                    } else {
                                        if (e instanceof MalformedURLException) {
                                            strValueOf = String.valueOf(s0Var.f7185d);
                                            if (strValueOf.length() != 0) {
                                                str = "Bad URL ".concat(strValueOf);
                                            } else {
                                                str = new String("Bad URL ");
                                            }
                                            throw new RuntimeException(str, e);
                                        }
                                        if (jlVar == null) {
                                            throw new ks2(e);
                                        }
                                        i = jlVar.f5432a;
                                        bb.c("Unexpected response code %d for %s", Integer.valueOf(i), s0Var.f7185d);
                                        if (bArr != null) {
                                            kr2Var = new kr2(i, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<sn2>) Collections.unmodifiableList(jlVar.f5433b));
                                            if (i == 401 && i != 403) {
                                                if (i >= 400 && i <= 499) {
                                                    throw new fj2(kr2Var);
                                                }
                                                if (i < 500 || i > 599) {
                                                    throw new x6(kr2Var);
                                                }
                                                throw new x6(kr2Var);
                                            }
                                            kq2Var = new se2(kr2Var);
                                            str2 = "auth";
                                        } else {
                                            kq2Var = new kq2();
                                            str2 = "network";
                                        }
                                    }
                                    b.v.c.N0(str2, s0Var, kq2Var);
                                }
                            }
                            throw th;
                        }
                    }
                    try {
                        int i3 = jlVar.f5432a;
                        List listUnmodifiableList = Collections.unmodifiableList(jlVar.f5433b);
                        if (i3 == 304) {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            of2 of2Var2 = s0Var.k;
                            if (of2Var2 == null) {
                                return new kr2(304, (byte[]) null, true, jElapsedRealtime2, (List<sn2>) listUnmodifiableList);
                            }
                            TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                            if (!listUnmodifiableList.isEmpty()) {
                                Iterator it = listUnmodifiableList.iterator();
                                while (it.hasNext()) {
                                    treeSet.add(((sn2) it.next()).f7331a);
                                }
                            }
                            ArrayList arrayList = new ArrayList(listUnmodifiableList);
                            List<sn2> list = of2Var2.h;
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    for (sn2 sn2Var : of2Var2.h) {
                                        if (!treeSet.contains(sn2Var.f7331a)) {
                                            arrayList.add(sn2Var);
                                        }
                                    }
                                }
                            } else if (!of2Var2.g.isEmpty()) {
                                for (Map.Entry<String, String> entry : of2Var2.g.entrySet()) {
                                    if (!treeSet.contains(entry.getKey())) {
                                        arrayList.add(new sn2(entry.getKey(), entry.getValue()));
                                    }
                                }
                            }
                            return new kr2(304, of2Var2.f6471a, true, jElapsedRealtime2, (List<sn2>) arrayList);
                        }
                        InputStream inputStream = jlVar.f5435d;
                        if (inputStream == null) {
                            inputStream = null;
                        }
                        if (inputStream != null) {
                            int i4 = jlVar.f5434c;
                            try {
                                pf pfVar = this.f8732a;
                                hq hqVar = new hq(pfVar, i4);
                                try {
                                    bArrA = pfVar.a(1024);
                                    while (true) {
                                        try {
                                            int i5 = inputStream.read(bArrA);
                                            if (i5 == -1) {
                                                break;
                                            }
                                            hqVar.write(bArrA, 0, i5);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            try {
                                                inputStream.close();
                                            } catch (IOException unused) {
                                                bb.a("Error occurred when closing InputStream", new Object[0]);
                                            }
                                            pfVar.b(bArrA);
                                            hqVar.close();
                                            throw th;
                                        }
                                    }
                                    byteArray = hqVar.toByteArray();
                                    try {
                                        inputStream.close();
                                    } catch (IOException unused2) {
                                        bb.a("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    pfVar.b(bArrA);
                                    hqVar.close();
                                } catch (Throwable th4) {
                                    th = th4;
                                    bArrA = null;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                bArr = null;
                                if (e instanceof SocketTimeoutException) {
                                    kq2Var = new u7();
                                    str2 = "socket";
                                } else {
                                    if (e instanceof MalformedURLException) {
                                        strValueOf = String.valueOf(s0Var.f7185d);
                                        if (strValueOf.length() != 0) {
                                            str = "Bad URL ".concat(strValueOf);
                                        } else {
                                            str = new String("Bad URL ");
                                        }
                                        throw new RuntimeException(str, e);
                                    }
                                    if (jlVar == null) {
                                        throw new ks2(e);
                                    }
                                    i = jlVar.f5432a;
                                    bb.c("Unexpected response code %d for %s", Integer.valueOf(i), s0Var.f7185d);
                                    if (bArr != null) {
                                        kr2Var = new kr2(i, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<sn2>) Collections.unmodifiableList(jlVar.f5433b));
                                        if (i == 401) {
                                        }
                                        kq2Var = new se2(kr2Var);
                                        str2 = "auth";
                                    } else {
                                        kq2Var = new kq2();
                                        str2 = "network";
                                    }
                                }
                                b.v.c.N0(str2, s0Var, kq2Var);
                            }
                        } else {
                            byteArray = new byte[0];
                        }
                        bArr = byteArray;
                        try {
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            if (bb.f3669a || jElapsedRealtime3 > 3000) {
                                Object[] objArr = new Object[5];
                                objArr[0] = s0Var;
                                objArr[1] = Long.valueOf(jElapsedRealtime3);
                                objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : "null";
                                objArr[3] = Integer.valueOf(i3);
                                objArr[4] = Integer.valueOf(s0Var.m.f3740b);
                                bb.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                            }
                            if (i3 < 200 || i3 > 299) {
                                throw new IOException();
                            }
                            return new kr2(i3, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<sn2>) listUnmodifiableList);
                        } catch (IOException e4) {
                            e = e4;
                            if (e instanceof SocketTimeoutException) {
                                kq2Var = new u7();
                                str2 = "socket";
                            } else {
                                if (e instanceof MalformedURLException) {
                                    strValueOf = String.valueOf(s0Var.f7185d);
                                    if (strValueOf.length() != 0) {
                                        str = "Bad URL ".concat(strValueOf);
                                    } else {
                                        str = new String("Bad URL ");
                                    }
                                    throw new RuntimeException(str, e);
                                }
                                if (jlVar == null) {
                                    throw new ks2(e);
                                }
                                i = jlVar.f5432a;
                                bb.c("Unexpected response code %d for %s", Integer.valueOf(i), s0Var.f7185d);
                                if (bArr != null) {
                                    kr2Var = new kr2(i, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<sn2>) Collections.unmodifiableList(jlVar.f5433b));
                                    if (i == 401) {
                                    }
                                    kq2Var = new se2(kr2Var);
                                    str2 = "auth";
                                } else {
                                    kq2Var = new kq2();
                                    str2 = "network";
                                }
                            }
                            b.v.c.N0(str2, s0Var, kq2Var);
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (IOException e6) {
                e = e6;
            }
            b.v.c.N0(str2, s0Var, kq2Var);
        }
    }
}
