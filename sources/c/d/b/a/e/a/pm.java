package c.d.b.a.e.a;

import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class pm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f6702c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f6703d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f6705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f6701b = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set<String> f6704e = new HashSet(Arrays.asList(new String[0]));

    public pm(String str) {
        List<String> listAsList;
        if (d()) {
            String[] strArr = new String[1];
            String strValueOf = String.valueOf(UUID.randomUUID().toString());
            strArr[0] = strValueOf.length() != 0 ? "network_request_".concat(strValueOf) : new String("network_request_");
            listAsList = Arrays.asList(strArr);
        } else {
            listAsList = new ArrayList<>();
        }
        this.f6705a = listAsList;
    }

    public static boolean d() {
        boolean z;
        synchronized (f6701b) {
            z = false;
            if (f6702c && f6703d) {
                z = true;
            }
        }
        return z;
    }

    public static void e(JsonWriter jsonWriter, Map<String, ?> map) throws IOException {
        if (map == null) {
            return;
        }
        jsonWriter.name("headers").beginArray();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!f6704e.contains(key)) {
                if (!(entry.getValue() instanceof List)) {
                    if (!(entry.getValue() instanceof String)) {
                        b.v.c.n1("Connection headers should be either Map<String, String> or Map<String, List<String>>");
                        break;
                    }
                    jsonWriter.beginObject();
                    jsonWriter.name("name").value(key);
                    jsonWriter.name("value").value((String) entry.getValue());
                    jsonWriter.endObject();
                } else {
                    for (String str : (List) entry.getValue()) {
                        jsonWriter.beginObject();
                        jsonWriter.name("name").value(key);
                        jsonWriter.name("value").value(str);
                        jsonWriter.endObject();
                    }
                }
            }
        }
        jsonWriter.endArray();
    }

    public final void a(HttpURLConnection httpURLConnection, byte[] bArr) {
        if (d()) {
            f("onNetworkRequest", new jm(new String(httpURLConnection.getURL().toString()), new String(httpURLConnection.getRequestMethod()), httpURLConnection.getRequestProperties() == null ? null : new HashMap(httpURLConnection.getRequestProperties()), bArr));
        }
    }

    public final void b(HttpURLConnection httpURLConnection, int i) {
        if (d()) {
            String responseMessage = null;
            f("onNetworkResponse", new lm(i, httpURLConnection.getHeaderFields() == null ? null : new HashMap(httpURLConnection.getHeaderFields())));
            if (i < 200 || i >= 300) {
                try {
                    responseMessage = httpURLConnection.getResponseMessage();
                } catch (IOException e2) {
                    String strValueOf = String.valueOf(e2.getMessage());
                    b.v.c.t1(strValueOf.length() != 0 ? "Can not get error message from error HttpURLConnection\n".concat(strValueOf) : new String("Can not get error message from error HttpURLConnection\n"));
                }
                f("onNetworkRequestError", new nm(responseMessage));
            }
        }
    }

    public final void c(String str) {
        if (d() && str != null) {
            f("onNetworkResponseBody", new mm(str.getBytes()));
        }
    }

    public final void f(String str, om omVar) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginObject();
            jsonWriter.name("timestamp").value(System.currentTimeMillis());
            jsonWriter.name("event").value(str);
            jsonWriter.name("components").beginArray();
            Iterator<String> it = this.f6705a.iterator();
            while (it.hasNext()) {
                jsonWriter.value(it.next());
            }
            jsonWriter.endArray();
            omVar.a(jsonWriter);
            jsonWriter.endObject();
            jsonWriter.flush();
            jsonWriter.close();
        } catch (IOException e2) {
            b.v.c.p1("unable to log", e2);
        }
        String string = stringWriter.toString();
        synchronized (pm.class) {
            b.v.c.s1("GMA Debug BEGIN");
            int i = 0;
            while (i < string.length()) {
                int i2 = i + 4000;
                String strValueOf = String.valueOf(string.substring(i, Math.min(i2, string.length())));
                b.v.c.s1(strValueOf.length() != 0 ? "GMA Debug CONTENT ".concat(strValueOf) : new String("GMA Debug CONTENT "));
                i = i2;
            }
            b.v.c.s1("GMA Debug FINISH");
        }
    }
}
