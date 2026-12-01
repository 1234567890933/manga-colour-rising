package c.b.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class x implements c.b.a.l.q<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.l.w.e.d f2746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2747b;

    public x(c.b.a.l.w.e.d dVar, c.b.a.l.u.c0.d dVar2) {
        this.f2746a = dVar;
        this.f2747b = dVar2;
    }

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<Bitmap> a(Uri uri, int i, int i2, c.b.a.l.o oVar) {
        c.b.a.l.u.w wVarC = this.f2746a.c(uri);
        if (wVarC == null) {
            return null;
        }
        return n.a(this.f2747b, (Drawable) ((c.b.a.l.w.e.b) wVarC).get(), i, i2);
    }

    @Override // c.b.a.l.q
    public boolean b(Uri uri, c.b.a.l.o oVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
