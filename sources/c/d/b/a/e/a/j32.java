package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class j32 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f5317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f5318b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f5317a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f5318b = cls2 != null;
    }

    public static boolean a() {
        return (f5317a == null || f5318b) ? false : true;
    }
}
