package c.b.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b implements c.b.a.l.r<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.r<Bitmap> f2686b;

    public b(c.b.a.l.u.c0.d dVar, c.b.a.l.r<Bitmap> rVar) {
        this.f2685a = dVar;
        this.f2686b = rVar;
    }

    @Override // c.b.a.l.d
    public boolean a(Object obj, File file, c.b.a.l.o oVar) {
        return this.f2686b.a((Bitmap) new e(((BitmapDrawable) ((c.b.a.l.u.w) obj).get()).getBitmap(), this.f2685a), file, oVar);
    }

    @Override // c.b.a.l.r
    public c.b.a.l.c b(c.b.a.l.o oVar) {
        return this.f2686b.b(oVar);
    }
}
