package c.d.b.a.e.a;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mm implements om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6086a;

    public mm(byte[] bArr) {
        this.f6086a = bArr;
    }

    @Override // c.d.b.a.e.a.om
    public final void a(JsonWriter jsonWriter) throws IOException {
        String str;
        byte[] bArr = this.f6086a;
        Object obj = pm.f6701b;
        jsonWriter.name("params").beginObject();
        int length = bArr.length;
        String strEncodeToString = Base64.encodeToString(bArr, 0);
        if (length >= 10000) {
            strEncodeToString = im.b(strEncodeToString);
            str = strEncodeToString != null ? "bodydigest" : "body";
            jsonWriter.name("bodylength").value(length);
            jsonWriter.endObject();
        }
        jsonWriter.name(str).value(strEncodeToString);
        jsonWriter.name("bodylength").value(length);
        jsonWriter.endObject();
    }
}
