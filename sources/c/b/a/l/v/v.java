package c.b.a.l.v;

/* JADX INFO: loaded from: classes.dex */
public class v<Model> implements n<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v<?> f2645a = new v<>();

    public static class a<Model> implements o<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<?> f2646a = new a<>();

        @Deprecated
        public a() {
        }

        @Override // c.b.a.l.v.o
        public n<Model, Model> b(r rVar) {
            return v.f2645a;
        }
    }

    public static class b<Model> implements c.b.a.l.t.d<Model> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Model f2647b;

        public b(Model model) {
            this.f2647b = model;
        }

        @Override // c.b.a.l.t.d
        public Class<Model> a() {
            return (Class<Model>) this.f2647b.getClass();
        }

        @Override // c.b.a.l.t.d
        public void b() {
        }

        @Override // c.b.a.l.t.d
        public void cancel() {
        }

        @Override // c.b.a.l.t.d
        public c.b.a.l.a e() {
            return c.b.a.l.a.LOCAL;
        }

        @Override // c.b.a.l.t.d
        public void f(c.b.a.e eVar, c.b.a.l.t.d.a<? super Model> aVar) {
            aVar.d(this.f2647b);
        }
    }

    @Deprecated
    public v() {
    }

    @Override // c.b.a.l.v.n
    public n.a<Model> a(Model model, int i, int i2, c.b.a.l.o oVar) {
        return new n.a<>(new c.b.a.q.d(model), new b(model));
    }

    @Override // c.b.a.l.v.n
    public boolean b(Model model) {
        return true;
    }
}
