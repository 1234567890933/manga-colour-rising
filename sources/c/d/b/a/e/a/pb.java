package c.d.b.a.e.a;

import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class pb implements ga, ob {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ob f6640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet<AbstractMap.SimpleEntry<String, f8<? super ob>>> f6641c = new HashSet<>();

    public pb(ob obVar) {
        this.f6640b = obVar;
    }

    @Override // c.d.b.a.e.a.qa
    public final void K(String str, String str2) {
        b.v.c.M0(this, str, str2);
    }

    @Override // c.d.b.a.e.a.ob
    public final void M0(String str, f8<? super ob> f8Var) {
        this.f6640b.M0(str, f8Var);
        this.f6641c.add(new AbstractMap.SimpleEntry<>(str, f8Var));
    }

    @Override // c.d.b.a.e.a.fa
    public final void c(String str, Map map) {
        try {
            b.v.c.Y0(this, str, c.d.b.a.a.v.u.B.f3184c.C(map));
        } catch (JSONException unused) {
            b.v.c.t1("Could not convert parameters to JSON.");
        }
    }

    @Override // c.d.b.a.e.a.ga, c.d.b.a.e.a.qa
    public final void g(String str) {
        this.f6640b.g(str);
    }

    @Override // c.d.b.a.e.a.fa
    public final void h0(String str, JSONObject jSONObject) {
        b.v.c.Y0(this, str, jSONObject);
    }

    @Override // c.d.b.a.e.a.qa
    public final void t(String str, JSONObject jSONObject) {
        b.v.c.M0(this, str, jSONObject.toString());
    }

    @Override // c.d.b.a.e.a.ob
    public final void x0(String str, f8<? super ob> f8Var) {
        this.f6640b.x0(str, f8Var);
        this.f6641c.remove(new AbstractMap.SimpleEntry(str, f8Var));
    }
}
