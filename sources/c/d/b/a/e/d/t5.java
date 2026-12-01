package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class t5 implements b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b6[] f9181a;

    public t5(b6... b6VarArr) {
        this.f9181a = b6VarArr;
    }

    @Override // c.d.b.a.e.d.b6
    public final c6 a(Class<?> cls) {
        for (b6 b6Var : this.f9181a) {
            if (b6Var.d(cls)) {
                return b6Var.a(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }

    @Override // c.d.b.a.e.d.b6
    public final boolean d(Class<?> cls) {
        for (b6 b6Var : this.f9181a) {
            if (b6Var.d(cls)) {
                return true;
            }
        }
        return false;
    }
}
