package c.d.b.a.e.a;

import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class sd0 implements q92<cl2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<tm> f7257a;

    public sd0(w92<tm> w92Var, w92<String> w92Var2) {
        this.f7257a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        tm tmVarB = ((pt) this.f7257a).b();
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        return new cl2(UUID.randomUUID().toString(), tmVarB, "native", new JSONObject(), true);
    }
}
