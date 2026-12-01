package c.b.a.l.v.y;

import android.net.Uri;
import c.b.a.l.v.g;
import c.b.a.l.v.n;
import c.b.a.l.v.o;
import c.b.a.l.v.r;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f2658b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<g, InputStream> f2659a;

    public static class a implements o<Uri, InputStream> {
        @Override // c.b.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new b(rVar.b(g.class, InputStream.class));
        }
    }

    public b(n<g, InputStream> nVar) {
        this.f2659a = nVar;
    }

    @Override // c.b.a.l.v.n
    public n.a<InputStream> a(Uri uri, int i, int i2, c.b.a.l.o oVar) {
        return this.f2659a.a(new g(uri.toString()), i, i2, oVar);
    }

    @Override // c.b.a.l.v.n
    public boolean b(Uri uri) {
        return f2658b.contains(uri.getScheme());
    }
}
