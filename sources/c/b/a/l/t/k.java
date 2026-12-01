package c.b.a.l.t;

import c.b.a.l.w.c.w;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f2368a;

    public static final class a implements e.a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.l.u.c0.b f2369a;

        public a(c.b.a.l.u.c0.b bVar) {
            this.f2369a = bVar;
        }

        @Override // c.b.a.l.t.e.a
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // c.b.a.l.t.e.a
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f2369a);
        }
    }

    public k(InputStream inputStream, c.b.a.l.u.c0.b bVar) {
        w wVar = new w(inputStream, bVar);
        this.f2368a = wVar;
        wVar.mark(5242880);
    }

    @Override // c.b.a.l.t.e
    public void b() {
        this.f2368a.c();
    }

    @Override // c.b.a.l.t.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InputStream a() {
        this.f2368a.reset();
        return this.f2368a;
    }
}
