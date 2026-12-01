package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class v4 implements b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v4 f9212a = new v4();

    @Override // c.d.b.a.e.d.b6
    public final c6 a(Class<?> cls) {
        if (!u4.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (c6) u4.j(cls.asSubclass(u4.class)).m(3, null, null);
        } catch (Exception e2) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e2);
        }
    }

    @Override // c.d.b.a.e.d.b6
    public final boolean d(Class<?> cls) {
        return u4.class.isAssignableFrom(cls);
    }
}
