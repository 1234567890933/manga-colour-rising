package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ia1 implements n81<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f5151a;

    public ia1(List<String> list) {
        this.f5151a = list;
    }

    @Override // c.d.b.a.e.a.n81
    public final /* bridge */ /* synthetic */ void c(JSONObject jSONObject) {
        try {
            jSONObject.put("eid", TextUtils.join(",", this.f5151a));
        } catch (JSONException unused) {
            b.v.c.w0("Failed putting experiment ids.");
        }
    }
}
