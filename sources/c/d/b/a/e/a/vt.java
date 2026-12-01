package c.d.b.a.e.a;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class vt implements q92<ii> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f8024a;

    public vt(w92<Context> w92Var) {
        this.f8024a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ii a() {
        Context contextB = ((gt) this.f8024a).b();
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        zb zbVarA = uVar.p.a(contextB, tm.t());
        vb<JSONObject> vbVar = wb.f8120b;
        nb nbVar = zbVarA.f8726a;
        return new hi(contextB, new ec(uVar.p.a(contextB, tm.t()).f8726a, "google.afma.sdkConstants.getSdkConstants", vbVar, vbVar));
    }
}
