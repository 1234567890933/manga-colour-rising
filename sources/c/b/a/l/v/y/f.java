package c.b.a.l.v.y;

import c.b.a.l.v.g;
import c.b.a.l.v.n;
import c.b.a.l.v.o;
import c.b.a.l.v.r;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class f implements n<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<g, InputStream> f2674a;

    public static class a implements o<URL, InputStream> {
        @Override // c.b.a.l.v.o
        public n<URL, InputStream> b(r rVar) {
            return new f(rVar.b(g.class, InputStream.class));
        }
    }

    public f(n<g, InputStream> nVar) {
        this.f2674a = nVar;
    }

    @Override // c.b.a.l.v.n
    public n.a<InputStream> a(URL url, int i, int i2, c.b.a.l.o oVar) {
        return this.f2674a.a(new g(url), i, i2, oVar);
    }

    @Override // c.b.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(URL url) {
        return true;
    }
}
