package c.b.a.p.h;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: loaded from: classes.dex */
public abstract class e<Z> extends i<ImageView, Z> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Animatable f2855d;

    public e(ImageView imageView) {
        super(imageView);
    }

    @Override // c.b.a.p.h.h
    public void b(Z z, c.b.a.p.i.b<? super Z> bVar) {
        l(z);
    }

    @Override // c.b.a.p.h.h
    public void c(Drawable drawable) {
        l(null);
        ((ImageView) this.f2856b).setImageDrawable(drawable);
    }

    @Override // c.b.a.m.i
    public void d() {
        Animatable animatable = this.f2855d;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // c.b.a.p.h.h
    public void e(Drawable drawable) {
        l(null);
        ((ImageView) this.f2856b).setImageDrawable(drawable);
    }

    @Override // c.b.a.p.h.h
    public void g(Drawable drawable) {
        this.f2857c.a();
        Animatable animatable = this.f2855d;
        if (animatable != null) {
            animatable.stop();
        }
        l(null);
        ((ImageView) this.f2856b).setImageDrawable(drawable);
    }

    @Override // c.b.a.m.i
    public void i() {
        Animatable animatable = this.f2855d;
        if (animatable != null) {
            animatable.start();
        }
    }

    public abstract void k(Z z);

    public final void l(Z z) {
        k(z);
        if (!(z instanceof Animatable)) {
            this.f2855d = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.f2855d = animatable;
        animatable.start();
    }
}
