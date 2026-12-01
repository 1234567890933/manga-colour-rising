package c.d.b.a.e.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b01 implements jv0<ue, ex0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f11 f3615a;

    public b01(f11 f11Var) {
        this.f3615a = f11Var;
    }

    @Override // c.d.b.a.e.a.jv0
    public final kv0<ue, ex0> a(String str, JSONObject jSONObject) {
        ue ueVarA = this.f3615a.a(str);
        if (ueVarA == null) {
            return null;
        }
        return new kv0<>(ueVarA, new ex0(), str);
    }
}
