package c.d.b.a.e.a;

import android.util.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nm implements om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6304a;

    public nm(String str) {
        this.f6304a = str;
    }

    @Override // c.d.b.a.e.a.om
    public final void a(JsonWriter jsonWriter) throws IOException {
        String str = this.f6304a;
        Object obj = pm.f6701b;
        jsonWriter.name("params").beginObject();
        if (str != null) {
            jsonWriter.name("error_description").value(str);
        }
        jsonWriter.endObject();
    }
}
