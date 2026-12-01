package c.d.b.a.e.a;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jm implements om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f5441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f5442d;

    public jm(String str, String str2, Map map, byte[] bArr) {
        this.f5439a = str;
        this.f5440b = str2;
        this.f5441c = map;
        this.f5442d = bArr;
    }

    @Override // c.d.b.a.e.a.om
    public final void a(JsonWriter jsonWriter) throws IOException {
        String str = this.f5439a;
        String str2 = this.f5440b;
        Map map = this.f5441c;
        byte[] bArr = this.f5442d;
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("uri").value(str);
        jsonWriter.name("verb").value(str2);
        jsonWriter.endObject();
        pm.e(jsonWriter, map);
        if (bArr != null) {
            jsonWriter.name("body").value(Base64.encodeToString(bArr, 0));
        }
        jsonWriter.endObject();
    }
}
