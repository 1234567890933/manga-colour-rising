package c.d.d.k.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f10446a = 0;

    public static abstract class a {
        public abstract d a();

        public abstract a b(c.a aVar);
    }

    static {
        Long l = 0L;
        String strD = l == null ? " expiresInSecs" : "";
        if (l == null) {
            strD = c.a.a.a.a.d(strD, " tokenCreationEpochInSecs");
        }
        if (!strD.isEmpty()) {
            throw new IllegalStateException(c.a.a.a.a.d("Missing required properties:", strD));
        }
        l.longValue();
        l.longValue();
    }

    public abstract String a();

    public abstract long b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract c.a f();

    public abstract long g();

    public boolean h() {
        c.a aVar = ((c.d.d.k.j.a) this).f10429c;
        return aVar == c.a.NOT_GENERATED || aVar == c.a.ATTEMPT_MIGRATION;
    }

    public abstract a i();
}
