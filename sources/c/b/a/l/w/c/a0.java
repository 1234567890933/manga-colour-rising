package c.b.a.l.w.c;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements c.b.a.l.q<Bitmap, Bitmap> {

    public static final class a implements c.b.a.l.u.w<Bitmap> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bitmap f2684b;

        public a(Bitmap bitmap) {
            this.f2684b = bitmap;
        }

        @Override // c.b.a.l.u.w
        public int b() {
            return c.b.a.r.j.d(this.f2684b);
        }

        @Override // c.b.a.l.u.w
        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // c.b.a.l.u.w
        public void d() {
        }

        @Override // c.b.a.l.u.w
        public Bitmap get() {
            return this.f2684b;
        }
    }

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<Bitmap> a(Bitmap bitmap, int i, int i2, c.b.a.l.o oVar) {
        return new a(bitmap);
    }

    @Override // c.b.a.l.q
    public /* bridge */ /* synthetic */ boolean b(Bitmap bitmap, c.b.a.l.o oVar) {
        return true;
    }
}
