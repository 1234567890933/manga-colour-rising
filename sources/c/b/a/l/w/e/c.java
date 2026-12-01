package c.b.a.l.w.e;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b<Drawable> {
    public c(Drawable drawable) {
        super(drawable);
    }

    @Override // c.b.a.l.u.w
    public int b() {
        return Math.max(1, this.f2759b.getIntrinsicHeight() * this.f2759b.getIntrinsicWidth() * 4);
    }

    @Override // c.b.a.l.u.w
    public Class<Drawable> c() {
        return this.f2759b.getClass();
    }

    @Override // c.b.a.l.u.w
    public void d() {
    }
}
