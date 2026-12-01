package c.b.a.l.v.y;

import android.content.Context;
import android.net.Uri;
import c.b.a.l.v.n;
import c.b.a.l.v.o;
import c.b.a.l.v.r;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2660a;

    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2661a;

        public a(Context context) {
            this.f2661a = context;
        }

        @Override // c.b.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new c(this.f2661a);
        }
    }

    public c(Context context) {
        this.f2660a = context.getApplicationContext();
    }

    @Override // c.b.a.l.v.n
    public n.a<InputStream> a(Uri uri, int i, int i2, c.b.a.l.o oVar) {
        Uri uri2 = uri;
        if (!b.v.c.M(i, i2)) {
            return null;
        }
        c.b.a.q.d dVar = new c.b.a.q.d(uri2);
        Context context = this.f2660a;
        return new n.a<>(dVar, c.b.a.l.t.p.b.c(context, uri2, new c.b.a.l.t.p.b.a(context.getContentResolver())));
    }

    @Override // c.b.a.l.v.n
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return b.v.c.L(uri2) && !uri2.getPathSegments().contains("video");
    }
}
