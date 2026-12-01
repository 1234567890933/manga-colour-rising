package c.d.b.a.e.a;

import android.util.JsonWriter;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lm implements om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f5887b;

    public lm(int i, Map map) {
        this.f5886a = i;
        this.f5887b = map;
    }

    @Override // c.d.b.a.e.a.om
    public final void a(JsonWriter jsonWriter) throws IOException {
        int i = this.f5886a;
        Map map = this.f5887b;
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("code").value(i);
        jsonWriter.endObject();
        pm.e(jsonWriter, map);
        jsonWriter.endObject();
    }
}
