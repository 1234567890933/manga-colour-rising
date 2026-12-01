package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i7 implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j7 f5130a;

    public i7(j7 j7Var) {
        this.f5130a = j7Var;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        if (this.f5130a == null) {
            return;
        }
        String str = map.get("name");
        if (str == null) {
            b.v.c.s1("Ad metadata with no name parameter.");
            str = "";
        }
        Bundle bundleJ = null;
        if (map.containsKey("info")) {
            try {
                bundleJ = c.d.b.a.a.v.b.h0.j(new JSONObject(map.get("info")));
            } catch (JSONException e2) {
                b.v.c.p1("Failed to convert ad metadata to JSON.", e2);
            }
        }
        if (bundleJ == null) {
            b.v.c.n1("Failed to convert ad metadata to Bundle.");
        } else {
            this.f5130a.a(str, bundleJ);
        }
    }
}
