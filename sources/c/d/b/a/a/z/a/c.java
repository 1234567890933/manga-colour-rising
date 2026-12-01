package c.d.b.a.a.z.a;

import android.os.Bundle;
import android.util.JsonReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f3209c = new Bundle();

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    public c(JsonReader jsonReader) throws IOException {
        byte b2;
        HashMap map = new HashMap();
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName = strNextName == null ? "" : strNextName;
            int iHashCode = strNextName.hashCode();
            if (iHashCode != -995427962) {
                if (iHashCode == -271442291 && strNextName.equals("signal_dictionary")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (strNextName.equals("params")) {
                b2 = 0;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                strNextString = jsonReader.nextString();
            } else if (b2 != 1) {
                jsonReader.skipValue();
            } else {
                map = new HashMap();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    map.put(jsonReader.nextName(), jsonReader.nextString());
                }
                jsonReader.endObject();
            }
        }
        this.f3207a = strNextString;
        jsonReader.endObject();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.f3209c.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }
}
