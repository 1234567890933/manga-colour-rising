package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class k92 {
    public static k92 b(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new g92(cls.getSimpleName()) : new h92(cls.getSimpleName());
    }

    public abstract void a(String str);
}
