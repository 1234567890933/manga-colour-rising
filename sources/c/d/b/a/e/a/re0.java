package c.d.b.a.e.a;

import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class re0 implements q92<oe0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<wf1> f7078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<JSONObject> f7079b;

    public re0(w92<wf1> w92Var, w92<JSONObject> w92Var2) {
        this.f7078a = w92Var;
        this.f7079b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        wf1 wf1VarB = ((n10) this.f7078a).b();
        JSONObject jSONObject = ((nd0) this.f7079b).f6246a.f5819a;
        Objects.requireNonNull(jSONObject, "Cannot return null from a non-@Nullable @Provides method");
        return new oe0(wf1VarB, jSONObject);
    }
}
