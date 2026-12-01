package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v7 implements f8<ir> {
    @Override // c.d.b.a.e.a.f8
    public final /* bridge */ /* synthetic */ void a(ir irVar, Map map) {
        ir irVar2 = irVar;
        if (irVar2.l0() != null) {
            irVar2.l0().zza();
        }
        c.d.b.a.a.v.a.o oVarB = irVar2.B();
        if (oVarB != null) {
            oVarB.a();
            return;
        }
        c.d.b.a.a.v.a.o oVarW = irVar2.W();
        if (oVarW != null) {
            oVarW.a();
        } else {
            b.v.c.t1("A GMSG tried to close something that wasn't an overlay.");
        }
    }
}
