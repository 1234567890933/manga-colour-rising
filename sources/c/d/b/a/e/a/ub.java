package c.d.b.a.e.a;

import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ub implements sb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sb f7654a = new ub();

    @Override // c.d.b.a.e.a.sb
    public final Object u(JSONObject jSONObject) {
        Charset charset = wb.f8119a;
        return new ByteArrayInputStream(jSONObject.toString().getBytes(wb.f8119a));
    }
}
