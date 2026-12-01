package c.b.a.l.w.c;

import android.graphics.Bitmap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e implements c.b.a.l.u.w<Bitmap>, c.b.a.l.u.s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap f2699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2700c;

    public e(Bitmap bitmap, c.b.a.l.u.c0.d dVar) {
        Objects.requireNonNull(bitmap, "Bitmap must not be null");
        this.f2699b = bitmap;
        Objects.requireNonNull(dVar, "BitmapPool must not be null");
        this.f2700c = dVar;
    }

    public static e e(Bitmap bitmap, c.b.a.l.u.c0.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // c.b.a.l.u.s
    public void a() {
        this.f2699b.prepareToDraw();
    }

    @Override // c.b.a.l.u.w
    public int b() {
        return c.b.a.r.j.d(this.f2699b);
    }

    @Override // c.b.a.l.u.w
    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // c.b.a.l.u.w
    public void d() {
        this.f2700c.e(this.f2699b);
    }

    @Override // c.b.a.l.u.w
    public Bitmap get() {
        return this.f2699b;
    }
}
