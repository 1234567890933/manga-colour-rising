package c.d.b.a.e.a;

import android.util.JsonReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class gg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<wf1> f4769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zf1 f4770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<fg1> f4771c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List<c.d.b.a.e.a.wf1>] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public gg1(JsonReader jsonReader) throws IOException {
        ?? EmptyList = Collections.emptyList();
        ArrayList arrayList = new ArrayList();
        jsonReader.beginObject();
        zf1 zf1Var = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("responses".equals(strNextName)) {
                jsonReader.beginArray();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if ("ad_configs".equals(strNextName2)) {
                        EmptyList = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            EmptyList.add(new wf1(jsonReader));
                        }
                        jsonReader.endArray();
                    } else if (strNextName2.equals("common")) {
                        zf1Var = new zf1(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            } else if (strNextName.equals("actions")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginObject();
                    String strNextString = null;
                    JSONObject jSONObjectC = null;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        if ("name".equals(strNextName3)) {
                            strNextString = jsonReader.nextString();
                        } else if ("info".equals(strNextName3)) {
                            jSONObjectC = c.d.b.a.a.v.b.h0.c(jsonReader);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    if (strNextString != null) {
                        arrayList.add(new fg1(strNextString, jSONObjectC));
                    }
                    jsonReader.endObject();
                }
            }
            jsonReader.endArray();
        }
        this.f4771c = arrayList;
        this.f4769a = EmptyList;
        this.f4770b = zf1Var == null ? new zf1(new JsonReader(new StringReader("{}"))) : zf1Var;
    }

    public static gg1 a(Reader reader) {
        try {
            try {
                gg1 gg1Var = new gg1(new JsonReader(reader));
                try {
                    reader.close();
                } catch (IOException unused) {
                }
                return gg1Var;
            } catch (Throwable th) {
                try {
                    reader.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException | JSONException e2) {
            throw new ag1(e2);
        }
    }
}
