package c.d.b.a.e.a;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class yf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8550a;

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public yf1(JsonReader jsonReader) throws IOException {
        byte b2;
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            int iHashCode = strNextName.hashCode();
            if (iHashCode != -1724546052) {
                if (iHashCode == 3059181 && strNextName.equals("code")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (strNextName.equals("description")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                jsonReader.nextInt();
            } else if (b2 != 1) {
                jsonReader.skipValue();
            } else {
                strNextString = jsonReader.nextString();
            }
        }
        jsonReader.endObject();
        this.f8550a = strNextString;
    }
}
