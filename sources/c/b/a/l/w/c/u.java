package c.b.a.l.w.c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class u implements c.b.a.l.u.w<BitmapDrawable>, c.b.a.l.u.s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f2739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.u.w<Bitmap> f2740c;

    public u(Resources resources, c.b.a.l.u.w<Bitmap> wVar) {
        Objects.requireNonNull(resources, "Argument must not be null");
        this.f2739b = resources;
        this.f2740c = wVar;
    }

    public static c.b.a.l.u.w<BitmapDrawable> e(Resources resources, c.b.a.l.u.w<Bitmap> wVar) {
        if (wVar == null) {
            return null;
        }
        return new u(resources, wVar);
    }

    @Override // c.b.a.l.u.s
    public void a() {
        c.b.a.l.u.w<Bitmap> wVar = this.f2740c;
        if (wVar instanceof c.b.a.l.u.s) {
            ((c.b.a.l.u.s) wVar).a();
        }
    }

    @Override // c.b.a.l.u.w
    public int b() {
        return this.f2740c.b();
    }

    @Override // c.b.a.l.u.w
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // c.b.a.l.u.w
    public void d() {
        this.f2740c.d();
    }

    @Override // c.b.a.l.u.w
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f2739b, this.f2740c.get());
    }
}
