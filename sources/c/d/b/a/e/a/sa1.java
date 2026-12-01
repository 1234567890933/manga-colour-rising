package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sa1 implements n81 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n81 f7241a = new sa1();

    @Override // c.d.b.a.e.a.n81
    public final void c(Object obj) {
        try {
            ((JSONObject) obj).getJSONObject("sdk_env").put("container_version", 12451000);
        } catch (JSONException unused) {
        }
    }
}
