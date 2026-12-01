package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class t52 implements a62 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a62[] f7414a;

    public t52(a62... a62VarArr) {
        this.f7414a = a62VarArr;
    }

    @Override // c.d.b.a.e.a.a62
    public final boolean a(Class<?> cls) {
        a62[] a62VarArr = this.f7414a;
        for (int i = 0; i < 2; i++) {
            if (a62VarArr[i].a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // c.d.b.a.e.a.a62
    public final z52 b(Class<?> cls) {
        a62[] a62VarArr = this.f7414a;
        for (int i = 0; i < 2; i++) {
            a62 a62Var = a62VarArr[i];
            if (a62Var.a(cls)) {
                return a62Var.b(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
