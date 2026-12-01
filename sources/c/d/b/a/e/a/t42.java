package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class t42 implements a62 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t42 f7410a = new t42();

    @Override // c.d.b.a.e.a.a62
    public final boolean a(Class<?> cls) {
        return x42.class.isAssignableFrom(cls);
    }

    @Override // c.d.b.a.e.a.a62
    public final z52 b(Class<?> cls) {
        if (!x42.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (z52) x42.s(cls.asSubclass(x42.class)).u(3, null, null);
        } catch (Exception e2) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e2);
        }
    }
}
