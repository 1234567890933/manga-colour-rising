package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class z91 implements o81<n81<JSONObject>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f8715a;

    public z91(Context context) {
        this.f8715a = hi.a(context);
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<n81<JSONObject>> zza() {
        return hu0.a(new n81(this) { // from class: c.d.b.a.e.a.y91

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final z91 f8514a;

            {
                this.f8514a = this;
            }

            @Override // c.d.b.a.e.a.n81
            public final void c(Object obj) {
                z91 z91Var = this.f8514a;
                JSONObject jSONObject = (JSONObject) obj;
                Objects.requireNonNull(z91Var);
                try {
                    jSONObject.put("gms_sdk_env", z91Var.f8715a);
                } catch (JSONException unused) {
                    b.v.c.w0("Failed putting version constants.");
                }
            }
        });
    }
}
