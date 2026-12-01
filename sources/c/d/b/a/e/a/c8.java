package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c8 implements f8<ir> {
    @Override // c.d.b.a.e.a.f8
    public final /* bridge */ /* synthetic */ void a(ir irVar, Map map) {
        ir irVar2 = irVar;
        if (map.keySet().contains("start")) {
            irVar2.w0(true);
        }
        if (map.keySet().contains("stop")) {
            irVar2.w0(false);
        }
    }
}
