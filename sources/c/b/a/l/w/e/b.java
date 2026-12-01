package c.b.a.l.w.e;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import c.b.a.l.u.s;
import c.b.a.l.u.w;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends Drawable> implements w<T>, s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f2759b;

    public b(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f2759b = t;
    }

    @Override // c.b.a.l.u.s
    public void a() {
        Bitmap bitmapB;
        T t = this.f2759b;
        if (t instanceof BitmapDrawable) {
            bitmapB = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof c.b.a.l.w.g.c)) {
            return;
        } else {
            bitmapB = ((c.b.a.l.w.g.c) t).b();
        }
        bitmapB.prepareToDraw();
    }

    @Override // c.b.a.l.u.w
    public Object get() {
        Drawable.ConstantState constantState = this.f2759b.getConstantState();
        return constantState == null ? this.f2759b : constantState.newDrawable();
    }
}
