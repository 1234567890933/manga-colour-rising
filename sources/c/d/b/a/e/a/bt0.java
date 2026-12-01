package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class bt0 implements gj1<zs0, at0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3791c;

    public bt0(Context context, String str, ji jiVar, String str2) {
        this.f3789a = context;
        this.f3790b = str;
        this.f3791c = str2;
    }

    @Override // c.d.b.a.e.a.gj1
    public final at0 a(zs0 zs0Var) throws Throwable {
        HttpURLConnection httpURLConnection;
        byte[] bytes;
        InputStreamReader inputStreamReader;
        bt0 bt0Var = this;
        String str = "doritos_v2";
        zs0 zs0Var2 = zs0Var;
        ai aiVar = zs0Var2.f8835b;
        String str2 = aiVar.f;
        JSONObject jSONObject = zs0Var2.f8834a;
        String str3 = bt0Var.f3791c;
        try {
            int iOptInt = jSONObject.optInt("http_timeout_millis", 60000);
            int i = aiVar.g;
            if (i != -2) {
                if (i != 1) {
                    throw new wp0(1);
                }
                List<String> list = aiVar.f3491a;
                if (list != null) {
                    b.v.c.n1(TextUtils.join(", ", list));
                }
                throw new wp0(2, "Error building request URL.");
            }
            at0 at0Var = new at0();
            String strValueOf = String.valueOf(bt0Var.f3790b);
            b.v.c.s1(strValueOf.length() != 0 ? "SDK version: ".concat(strValueOf) : new String("SDK version: "));
            String strValueOf2 = String.valueOf(str2);
            b.v.c.h1(strValueOf2.length() != 0 ? "AdRequestServiceImpl: Sending request: ".concat(strValueOf2) : new String("AdRequestServiceImpl: Sending request: "));
            URL url = new URL(str2);
            HashMap map = new HashMap();
            long jC = c.d.b.a.a.v.u.B.j.c();
            int i2 = 0;
            while (true) {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                try {
                    try {
                        c.d.b.a.a.v.u.B.f3184c.A(bt0Var.f3789a, bt0Var.f3790b, false, httpURLConnection2, false, iOptInt);
                        if (!aiVar.f3495e || TextUtils.isEmpty(str3)) {
                            httpURLConnection = httpURLConnection2;
                        } else {
                            httpURLConnection = httpURLConnection2;
                            try {
                                try {
                                    httpURLConnection.addRequestProperty("Cookie", str3);
                                } catch (wp0 e2) {
                                    e = e2;
                                    if (!((Boolean) ct2.j.f.a(w2.N4)).booleanValue()) {
                                        throw e;
                                    }
                                    at0Var.f3578d = c.d.b.a.a.v.u.B.j.c() - jC;
                                }
                            } catch (Throwable th) {
                                th = th;
                                httpURLConnection.disconnect();
                                throw th;
                            }
                        }
                        if (aiVar.f3494d) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pii");
                            if (jSONObjectOptJSONObject != null) {
                                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos", ""))) {
                                    httpURLConnection.addRequestProperty("x-afma-drt-cookie", jSONObjectOptJSONObject.optString("doritos", ""));
                                }
                                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString(str, ""))) {
                                    httpURLConnection.addRequestProperty("x-afma-drt-v2-cookie", jSONObjectOptJSONObject.optString(str, ""));
                                }
                            } else {
                                b.v.c.w0("DSID signal does not exist.");
                            }
                        }
                        BufferedOutputStream bufferedOutputStream = null;
                        if (TextUtils.isEmpty(aiVar.f3493c)) {
                            bytes = null;
                        } else {
                            httpURLConnection.setDoOutput(true);
                            bytes = aiVar.f3493c.getBytes();
                            httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream2.write(bytes);
                                    try {
                                        bufferedOutputStream2.close();
                                    } catch (IOException unused) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    if (bufferedOutputStream != null) {
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        pm pmVar = new pm(null);
                        pmVar.a(httpURLConnection, bytes);
                        int responseCode = httpURLConnection.getResponseCode();
                        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
                            String key = entry.getKey();
                            List<String> value = entry.getValue();
                            if (map.containsKey(key)) {
                                ((List) map.get(key)).addAll(value);
                            } else {
                                map.put(key, new ArrayList(value));
                                str = str;
                            }
                        }
                        String str4 = str;
                        pmVar.b(httpURLConnection, responseCode);
                        at0Var.f3575a = responseCode;
                        at0Var.f3576b = map;
                        at0Var.f3577c = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                InputStreamReader inputStreamReader2 = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                                    StringBuilder sb = new StringBuilder(8192);
                                    char[] cArr = new char[2048];
                                    while (true) {
                                        int i3 = inputStreamReader2.read(cArr);
                                        if (i3 == -1) {
                                            break;
                                        }
                                        sb.append(cArr, 0, i3);
                                    }
                                    String string = sb.toString();
                                    try {
                                        inputStreamReader2.close();
                                    } catch (IOException unused3) {
                                    }
                                    pmVar.c(string);
                                    at0Var.f3577c = string;
                                    if (TextUtils.isEmpty(string)) {
                                        if (!((Boolean) ct2.j.f.a(w2.c3)).booleanValue()) {
                                            throw new wp0(3);
                                        }
                                    }
                                    at0Var.f3578d = c.d.b.a.a.v.u.B.j.c() - jC;
                                    break;
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStreamReader = inputStreamReader2;
                                    if (inputStreamReader != null) {
                                        try {
                                            inputStreamReader.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                inputStreamReader = null;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                StringBuilder sb2 = new StringBuilder(46);
                                sb2.append("Received error HTTP response code: ");
                                sb2.append(responseCode);
                                b.v.c.t1(sb2.toString());
                                StringBuilder sb3 = new StringBuilder(46);
                                sb3.append("Received error HTTP response code: ");
                                sb3.append(responseCode);
                                throw new wp0(1, sb3.toString());
                            }
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (TextUtils.isEmpty(headerField)) {
                                b.v.c.t1("No location header to follow redirect.");
                                throw new wp0(1, "No location header to follow redirect");
                            }
                            url = new URL(headerField);
                            int i4 = i2 + 1;
                            if (i4 > ((Integer) ct2.j.f.a(w2.N2)).intValue()) {
                                b.v.c.t1("Too many redirects.");
                                throw new wp0(1, "Too many redirects");
                            }
                            httpURLConnection.disconnect();
                            bt0Var = this;
                            i2 = i4;
                            str = str4;
                        }
                    } catch (wp0 e3) {
                        e = e3;
                        httpURLConnection = httpURLConnection2;
                    } catch (Throwable th6) {
                        th = th6;
                        httpURLConnection = httpURLConnection2;
                    }
                } catch (wp0 e4) {
                    e = e4;
                    httpURLConnection = httpURLConnection2;
                } catch (Throwable th7) {
                    th = th7;
                    httpURLConnection = httpURLConnection2;
                }
            }
            httpURLConnection.disconnect();
            return at0Var;
        } catch (IOException e5) {
            String strValueOf3 = String.valueOf(e5.getMessage());
            String strConcat = strValueOf3.length() != 0 ? "Error while connecting to ad server: ".concat(strValueOf3) : new String("Error while connecting to ad server: ");
            b.v.c.t1(strConcat);
            throw new wp0(strConcat, e5);
        }
    }
}
