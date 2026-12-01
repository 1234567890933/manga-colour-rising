package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class vx implements q92<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<wf1> f8054a;

    public vx(w92<wf1> w92Var) {
        this.f8054a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        try {
            return new JSONObject(((n10) this.f8054a).b().y);
        } catch (JSONException unused) {
            return null;
        }
    }
}
