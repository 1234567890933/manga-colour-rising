package c.b.a.l.w.h;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import c.b.a.l.o;
import c.b.a.l.u.w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e<Bitmap, byte[]> f2793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e<c.b.a.l.w.g.c, byte[]> f2794c;

    public c(c.b.a.l.u.c0.d dVar, e<Bitmap, byte[]> eVar, e<c.b.a.l.w.g.c, byte[]> eVar2) {
        this.f2792a = dVar;
        this.f2793b = eVar;
        this.f2794c = eVar2;
    }

    @Override // c.b.a.l.w.h.e
    public w<byte[]> a(w<Drawable> wVar, o oVar) {
        Drawable drawable = wVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f2793b.a(c.b.a.l.w.c.e.e(((BitmapDrawable) drawable).getBitmap(), this.f2792a), oVar);
        }
        if (drawable instanceof c.b.a.l.w.g.c) {
            return this.f2794c.a(wVar, oVar);
        }
        return null;
    }
}
