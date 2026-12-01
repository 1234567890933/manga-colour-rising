package c.b.a.l.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f2510a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f2511b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f2512c = new c();

    public class a extends k {
        @Override // c.b.a.l.u.k
        public boolean a() {
            return false;
        }

        @Override // c.b.a.l.u.k
        public boolean b() {
            return false;
        }

        @Override // c.b.a.l.u.k
        public boolean c(c.b.a.l.a aVar) {
            return false;
        }

        @Override // c.b.a.l.u.k
        public boolean d(boolean z, c.b.a.l.a aVar, c.b.a.l.c cVar) {
            return false;
        }
    }

    public class b extends k {
        @Override // c.b.a.l.u.k
        public boolean a() {
            return true;
        }

        @Override // c.b.a.l.u.k
        public boolean b() {
            return false;
        }

        @Override // c.b.a.l.u.k
        public boolean c(c.b.a.l.a aVar) {
            return (aVar == c.b.a.l.a.DATA_DISK_CACHE || aVar == c.b.a.l.a.MEMORY_CACHE) ? false : true;
        }

        @Override // c.b.a.l.u.k
        public boolean d(boolean z, c.b.a.l.a aVar, c.b.a.l.c cVar) {
            return false;
        }
    }

    public class c extends k {
        @Override // c.b.a.l.u.k
        public boolean a() {
            return true;
        }

        @Override // c.b.a.l.u.k
        public boolean b() {
            return true;
        }

        @Override // c.b.a.l.u.k
        public boolean c(c.b.a.l.a aVar) {
            return aVar == c.b.a.l.a.REMOTE;
        }

        @Override // c.b.a.l.u.k
        public boolean d(boolean z, c.b.a.l.a aVar, c.b.a.l.c cVar) {
            return ((z && aVar == c.b.a.l.a.DATA_DISK_CACHE) || aVar == c.b.a.l.a.LOCAL) && cVar == c.b.a.l.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(c.b.a.l.a aVar);

    public abstract boolean d(boolean z, c.b.a.l.a aVar, c.b.a.l.c cVar);
}
