package c.d.b.a.e.a;

import java.util.Objects;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kc implements is1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mc f5592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5593b;

    public kc(mc mcVar, Object obj) {
        this.f5592a = mcVar;
        this.f5593b = obj;
    }

    @Override // c.d.b.a.e.a.is1
    public final ct1 a(Object obj) throws JSONException {
        mc mcVar = this.f5592a;
        Object obj2 = this.f5593b;
        Objects.requireNonNull(mcVar);
        dn dnVar = new dn();
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        String string = UUID.randomUUID().toString();
        e8.p.b(string, new lc(mcVar, dnVar));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", string);
        jSONObject.put("args", (JSONObject) obj2);
        ((ob) obj).t("google.afma.activeView.handleUpdate", jSONObject);
        return dnVar;
    }
}
