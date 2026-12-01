package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h8 implements f8<ir> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i8 f4936a;

    public h8(i8 i8Var) {
        this.f4936a = i8Var;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(ir irVar, Map map) {
        ir irVar2 = irVar;
        boolean zEquals = "1".equals(map.get("transparentBackground"));
        boolean zEquals2 = "1".equals(map.get("blur"));
        float f = 0.0f;
        try {
            if (map.get("blurRadius") != null) {
                f = Float.parseFloat((String) map.get("blurRadius"));
            }
        } catch (NumberFormatException e2) {
            b.v.c.p1("Fail to parse float", e2);
        }
        i8 i8Var = this.f4936a;
        synchronized (i8Var) {
            i8Var.f5136a = zEquals;
            i8Var.f5139d.set(true);
        }
        i8 i8Var2 = this.f4936a;
        synchronized (i8Var2) {
            i8Var2.f5137b = zEquals2;
            i8Var2.f5138c = f;
        }
        irVar2.n0(zEquals);
    }
}
