package c.b.a.l.w.g;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import c.b.a.l.s;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f2770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2773e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public Paint j;
    public Rect k;

    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f2774a;

        public a(g gVar) {
            this.f2774a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new c(this);
        }
    }

    public c(Context context, c.b.a.k.a aVar, s<Bitmap> sVar, int i, int i2, Bitmap bitmap) {
        a aVar2 = new a(new g(c.b.a.b.b(context), aVar, i, i2, sVar, bitmap));
        this.f = true;
        this.h = -1;
        this.f2770b = aVar2;
    }

    @Override // c.b.a.l.w.g.g.b
    public void a() {
        Object callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        g gVar = this.f2770b.f2774a;
        g.a aVar = gVar.i;
        if ((aVar != null ? aVar.f : -1) == gVar.f2776a.d() - 1) {
            this.g++;
        }
        int i = this.h;
        if (i == -1 || this.g < i) {
            return;
        }
        stop();
    }

    public Bitmap b() {
        return this.f2770b.f2774a.l;
    }

    public final Paint c() {
        if (this.j == null) {
            this.j = new Paint(2);
        }
        return this.j;
    }

    public final void d() {
        b.v.c.d(!this.f2773e, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f2770b.f2774a.f2776a.d() != 1) {
            if (this.f2771c) {
                return;
            }
            this.f2771c = true;
            g gVar = this.f2770b.f2774a;
            if (gVar.j) {
                throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
            }
            if (gVar.f2778c.contains(this)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean zIsEmpty = gVar.f2778c.isEmpty();
            gVar.f2778c.add(this);
            if (zIsEmpty && !gVar.f) {
                gVar.f = true;
                gVar.j = false;
                gVar.a();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f2773e) {
            return;
        }
        if (this.i) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.k == null) {
                this.k = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.k);
            this.i = false;
        }
        g gVar = this.f2770b.f2774a;
        g.a aVar = gVar.i;
        Bitmap bitmap = aVar != null ? aVar.h : gVar.l;
        if (this.k == null) {
            this.k = new Rect();
        }
        canvas.drawBitmap(bitmap, (Rect) null, this.k, c());
    }

    public final void e() {
        this.f2771c = false;
        g gVar = this.f2770b.f2774a;
        gVar.f2778c.remove(this);
        if (gVar.f2778c.isEmpty()) {
            gVar.f = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2770b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2770b.f2774a.q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2770b.f2774a.p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f2771c;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.i = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        c().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        c().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        b.v.c.d(!this.f2773e, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f = z;
        if (!z) {
            e();
        } else if (this.f2772d) {
            d();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f2772d = true;
        this.g = 0;
        if (this.f) {
            d();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f2772d = false;
        e();
    }

    public c(a aVar) {
        this.f = true;
        this.h = -1;
        this.f2770b = aVar;
    }
}
