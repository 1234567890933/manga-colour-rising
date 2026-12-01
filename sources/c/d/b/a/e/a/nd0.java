package c.d.b.a.e.a;

import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class nd0 implements q92<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ld0 f6246a;

    public nd0(ld0 ld0Var) {
        this.f6246a = ld0Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        JSONObject jSONObject = this.f6246a.f5819a;
        Objects.requireNonNull(jSONObject, "Cannot return null from a non-@Nullable @Provides method");
        return jSONObject;
    }
}
