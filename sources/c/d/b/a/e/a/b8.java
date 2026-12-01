package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b8 implements f8<ir> {
    @Override // c.d.b.a.e.a.f8
    public final void a(ir irVar, Map map) {
        ir irVar2 = irVar;
        if (map.keySet().contains("start")) {
            pr prVar = (pr) irVar2.L0();
            synchronized (prVar.f6748e) {
            }
            prVar.x++;
            prVar.p();
            return;
        }
        if (map.keySet().contains("stop")) {
            pr prVar2 = (pr) irVar2.L0();
            prVar2.x--;
            prVar2.p();
        } else if (map.keySet().contains("cancel")) {
            pr prVar3 = (pr) irVar2.L0();
            yn2 yn2Var = prVar3.f6746c;
            if (yn2Var != null) {
                yn2Var.a(zn2.DELAY_PAGE_LOAD_CANCELLED_AD);
            }
            prVar3.w = true;
            prVar3.p();
            prVar3.f6745b.destroy();
        }
    }
}
