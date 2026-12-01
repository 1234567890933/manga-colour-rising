package c.b.a.l.v.y;

import android.content.Context;
import android.net.Uri;
import c.b.a.l.v.n;
import c.b.a.l.v.o;
import c.b.a.l.v.r;
import c.b.a.l.w.c.b0;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class d implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2662a;

    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2663a;

        public a(Context context) {
            this.f2663a = context;
        }

        @Override // c.b.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new d(this.f2663a);
        }
    }

    public d(Context context) {
        this.f2662a = context.getApplicationContext();
    }

    @Override // c.b.a.l.v.n
    public n.a<InputStream> a(Uri uri, int i, int i2, c.b.a.l.o oVar) {
        Uri uri2 = uri;
        if (b.v.c.M(i, i2)) {
            Long l = (Long) oVar.c(b0.f2687d);
            if (l != null && l.longValue() == -1) {
                c.b.a.q.d dVar = new c.b.a.q.d(uri2);
                Context context = this.f2662a;
                return new n.a<>(dVar, c.b.a.l.t.p.b.c(context, uri2, new c.b.a.l.t.p.b.C0055b(context.getContentResolver())));
            }
        }
        return null;
    }

    @Override // c.b.a.l.v.n
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return b.v.c.L(uri2) && uri2.getPathSegments().contains("video");
    }
}
