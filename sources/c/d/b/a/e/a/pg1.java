package c.d.b.a.e.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class pg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f6666a;

    public pg1(JSONObject jSONObject) {
        this.f6666a = jSONObject;
    }

    public final int a() {
        int iOptInt = this.f6666a.optInt("media_type", -1);
        if (iOptInt != 0) {
            return iOptInt != 1 ? 3 : 1;
        }
        return 2;
    }
}
