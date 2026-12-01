package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public class v3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f7845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7846c;

    public v3(String str, T t, int i) {
        this.f7844a = str;
        this.f7845b = t;
        this.f7846c = i;
    }

    public static v3<Boolean> a(String str, boolean z) {
        return new v3<>(str, Boolean.valueOf(z), 1);
    }

    public static v3<Long> b(String str, long j) {
        return new v3<>(str, Long.valueOf(j), 2);
    }

    public static v3<String> c(String str, String str2) {
        return new v3<>(str, str2, 4);
    }

    public final T d() {
        t4 t4Var = u4.f7619a.get();
        if (t4Var == null) {
            throw new IllegalStateException("Flag is not initialized.");
        }
        int i = this.f7846c - 1;
        if (i == 0) {
            return (T) t4Var.d(this.f7844a, ((Boolean) this.f7845b).booleanValue());
        }
        if (i != 1) {
            return i != 2 ? (T) t4Var.b(this.f7844a, (String) this.f7845b) : (T) t4Var.c(this.f7844a, ((Double) this.f7845b).doubleValue());
        }
        return (T) t4Var.a(this.f7844a, ((Long) this.f7845b).longValue());
    }
}
