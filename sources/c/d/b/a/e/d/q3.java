package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f9120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f9121b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f9120a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f9121b = cls2 != null;
    }

    public static boolean a() {
        return (f9120a == null || f9121b) ? false : true;
    }
}
