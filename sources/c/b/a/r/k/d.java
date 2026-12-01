package c.b.a.r.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    public static class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f2901a;

        public b() {
            super(null);
        }

        @Override // c.b.a.r.k.d
        public void a() {
            if (this.f2901a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public d(a aVar) {
    }

    public abstract void a();
}
