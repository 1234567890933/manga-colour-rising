package c.d.b.a.e.a;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class t7 implements f8<ir> {
    @Override // c.d.b.a.e.a.f8
    public final /* bridge */ /* synthetic */ void a(ir irVar, Map map) {
        JSONObject jSONObjectB;
        ir irVar2 = irVar;
        z4 z4VarX = irVar2.X();
        if (z4VarX == null || (jSONObjectB = z4VarX.b()) == null) {
            irVar2.h0("nativeAdViewSignalsReady", new JSONObject());
        } else {
            irVar2.h0("nativeAdViewSignalsReady", jSONObjectB);
        }
    }
}
