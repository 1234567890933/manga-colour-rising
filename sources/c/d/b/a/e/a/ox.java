package c.d.b.a.e.a;

import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ox implements q92<cl2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<wf1> f6560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f6561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<JSONObject> f6562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<String> f6563d;

    public ox(w92<wf1> w92Var, w92<tm> w92Var2, w92<JSONObject> w92Var3, w92<String> w92Var4) {
        this.f6560a = w92Var;
        this.f6561b = w92Var2;
        this.f6562c = w92Var3;
        this.f6563d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        ((n10) this.f6560a).b();
        tm tmVarB = ((pt) this.f6561b).b();
        JSONObject jSONObjectA = this.f6562c.a();
        String strA = this.f6563d.a();
        boolean zEquals = "native".equals(strA);
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        return new cl2(UUID.randomUUID().toString(), tmVarB, strA, jSONObjectA, zEquals);
    }
}
