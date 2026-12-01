package c.d.b.a.e.a;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f8745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8749e;
    public final long f;
    public final boolean g;
    public final yf1 h;

    public zf1(JsonReader jsonReader) throws IOException {
        List<String> listEmptyList = Collections.emptyList();
        jsonReader.beginObject();
        String strNextString = "";
        long jNextLong = 0;
        yf1 yf1Var = null;
        int iNextInt = 0;
        int iNextInt2 = 0;
        boolean zNextBoolean = false;
        String strNextString2 = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("nofill_urls".equals(strNextName)) {
                listEmptyList = c.d.b.a.a.v.b.h0.b(jsonReader);
            } else if ("refresh_interval".equals(strNextName)) {
                iNextInt = jsonReader.nextInt();
            } else if ("gws_query_id".equals(strNextName)) {
                strNextString = jsonReader.nextString();
            } else if ("analytics_query_ad_event_id".equals(strNextName)) {
                strNextString2 = jsonReader.nextString();
            } else if ("is_idless".equals(strNextName)) {
                zNextBoolean = jsonReader.nextBoolean();
            } else if ("response_code".equals(strNextName)) {
                iNextInt2 = jsonReader.nextInt();
            } else if ("latency".equals(strNextName)) {
                jNextLong = jsonReader.nextLong();
            } else {
                if (((Boolean) ct2.j.f.a(w2.M4)).booleanValue() && "public_error".equals(strNextName) && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                    yf1Var = new yf1(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
        }
        jsonReader.endObject();
        this.f8745a = listEmptyList;
        this.f8747c = iNextInt;
        this.f8746b = strNextString;
        this.f8748d = strNextString2;
        this.f8749e = iNextInt2;
        this.f = jNextLong;
        this.h = yf1Var;
        this.g = zNextBoolean;
    }
}
