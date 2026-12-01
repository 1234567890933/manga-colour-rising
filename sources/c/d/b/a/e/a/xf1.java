package c.d.b.a.e.a;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8364c;

    public xf1(int i, int i2, boolean z) {
        this.f8362a = i;
        this.f8363b = i2;
        this.f8364c = z;
    }

    public static List<xf1> a(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            int iNextInt = 0;
            int iNextInt2 = 0;
            boolean zNextBoolean = false;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if ("width".equals(strNextName)) {
                    iNextInt = jsonReader.nextInt();
                } else if ("height".equals(strNextName)) {
                    iNextInt2 = jsonReader.nextInt();
                } else if ("is_fluid_height".equals(strNextName)) {
                    zNextBoolean = jsonReader.nextBoolean();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            arrayList.add(new xf1(iNextInt, iNextInt2, zNextBoolean));
        }
        jsonReader.endArray();
        return arrayList;
    }
}
