package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a8 implements f8<ir> {
    @Override // c.d.b.a.e.a.f8
    public final /* bridge */ /* synthetic */ void a(ir irVar, Map map) {
        ir irVar2 = irVar;
        String str = (String) map.get("action");
        if ("pause".equals(str)) {
            irVar2.a();
        } else if ("resume".equals(str)) {
            irVar2.e();
        }
    }
}
