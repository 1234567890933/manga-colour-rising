package c.d.d.k.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    public static abstract class a {
        public abstract e a();

        public abstract a b(long j);
    }

    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public static a a() {
        c.d.d.k.k.b.C0099b c0099b = new c.d.d.k.k.b.C0099b();
        c0099b.b(0L);
        return c0099b;
    }

    public abstract b b();

    public abstract String c();

    public abstract long d();
}
